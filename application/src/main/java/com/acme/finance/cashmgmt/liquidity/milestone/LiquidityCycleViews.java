package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityCycleViews {
    private LiquidityCycleViews() {}

    public static LiquidityCycleView toLiquidityCycleView(LiquidityCycle item) {
        return new LiquidityCycleView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                item.getSource(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getGraceDays()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityCycleView> toLiquidityCycleViews(List<LiquidityCycle> items) {
        List<LiquidityCycleView> views = new ArrayList<>();
        for (LiquidityCycle item : items) {
            views.add(toLiquidityCycleView(item));
        }
        return views;
    }

    public static double sumLiquidityCycleView(LiquidityCycleView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return (double) parsedCreatedAt + (double) parsedGraceDays + parsedFloorValue;
    }
}
