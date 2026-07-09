package com.anonyser.regear;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;
import org.slf4j.LoggerFactory;

/**
 * Dev launcher: run a RuneLite client with Regear loaded and route its [bank]/[apply] debug lines
 * somewhere greppable. Which slf4j backend answers depends on the test classpath (RuneLite's logback
 * or the slf4j-simple test dependency), so cover both: under simple, lines land in
 * ~/.runelite/regear-dev.log (properties must be set before the first logger is created); under
 * logback the properties are inert and the lines go to the client log.
 */
public class RegearPluginTest
{
	public static void main(String[] args) throws Exception
	{
		System.setProperty("org.slf4j.simpleLogger.log.com.anonyser", "debug");
		System.setProperty("org.slf4j.simpleLogger.logFile",
			System.getProperty("user.home") + "/.runelite/regear-dev.log");
		final org.slf4j.Logger logger = LoggerFactory.getLogger("com.anonyser");
		if (logger instanceof Logger)
		{
			((Logger) logger).setLevel(Level.DEBUG);
		}
		ExternalPluginManager.loadBuiltin(RegearPlugin.class);
		RuneLite.main(args);
	}
}
