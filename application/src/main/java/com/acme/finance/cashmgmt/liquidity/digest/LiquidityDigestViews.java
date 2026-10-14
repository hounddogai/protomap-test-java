package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityDigestViews {
    private LiquidityDigestViews() {}

    public static LiquidityDigestView toLiquidityDigestView(LiquidityDigest item) {
        return new LiquidityDigestView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getChecksum(), 80),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getEndsAt()),
                item.getRegion(),
                Text.truncate(item.getDescription(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getLimit()),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityDigestView> toLiquidityDigestViews(List<LiquidityDigest> items) {
        List<LiquidityDigestView> views = new ArrayList<>();
        for (LiquidityDigest item : items) {
            views.add(toLiquidityDigestView(item));
        }
        return views;
    }

    public static double sumLiquidityDigestView(LiquidityDigestView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return (double) parsedValueDate + (double) parsedEndsAt + parsedFloorValue;
    }
}
