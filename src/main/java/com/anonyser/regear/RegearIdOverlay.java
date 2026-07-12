package com.anonyser.regear;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import javax.inject.Inject;
import net.runelite.api.widgets.WidgetItem;
import net.runelite.client.ui.FontManager;
import net.runelite.client.ui.overlay.WidgetItemOverlay;

/**
 * Draws each item's id in small white text over items in the bank, inventory and worn equipment,
 * so ids are easy to read while building a Regear list. Gated by a single config toggle.
 */
class RegearIdOverlay extends WidgetItemOverlay
{
	private final RegearConfig config;

	@Inject
	RegearIdOverlay(RegearConfig config)
	{
		this.config = config;
		showOnInventory();
		showOnBank();
		showOnEquipment();
	}

	@Override
	public void renderItemOverlay(Graphics2D graphics, int itemId, WidgetItem widgetItem)
	{
		if (!config.showItemIds())
		{
			return;
		}
		final Rectangle bounds = widgetItem.getCanvasBounds();
		if (bounds == null)
		{
			return;
		}
		final String text = Integer.toString(itemId);
		graphics.setFont(FontManager.getRunescapeSmallFont());
		final FontMetrics fm = graphics.getFontMetrics();
		final int x = bounds.x + 1;
		final int y = bounds.y + bounds.height - 2;
		// A filled backing strip keeps the id readable over item art and over other plugins' text
		// (charge counts and the like); bottom-left keeps it clear of the game's own quantity text.
		graphics.setColor(new Color(0, 0, 0, 180));
		graphics.fillRect(x - 1, y - fm.getAscent(), fm.stringWidth(text) + 3, fm.getAscent() + 3);
		graphics.setColor(Color.WHITE);
		graphics.drawString(text, x, y);
	}
}
