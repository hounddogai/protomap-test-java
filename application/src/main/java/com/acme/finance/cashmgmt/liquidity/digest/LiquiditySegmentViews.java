package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquiditySegmentViews {
    private LiquiditySegmentViews() {}

    public static LiquiditySegmentView toLiquiditySegmentView(LiquiditySegment item) {
        return new LiquiditySegmentView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getChecksum(), 80),
                item.getPhone(),
                Integer.toString(item.getQuantity()),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquiditySegmentView> toLiquiditySegmentViews(List<LiquiditySegment> items) {
        List<LiquiditySegmentView> views = new ArrayList<>();
        for (LiquiditySegment item : items) {
            views.add(toLiquiditySegmentView(item));
        }
        return views;
    }

    public static double sumLiquiditySegmentView(LiquiditySegmentView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedFloorValue + (double) parsedQuantity;
    }
}
