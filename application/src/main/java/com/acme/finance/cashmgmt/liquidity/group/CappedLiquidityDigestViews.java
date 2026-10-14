package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedLiquidityDigestViews {
    private CappedLiquidityDigestViews() {}

    public static CappedLiquidityDigestView toCappedLiquidityDigestView(CappedLiquidityDigest item) {
        return new CappedLiquidityDigestView(
                item.getCode(),
                item.getTitle(),
                item.getGlAccount(),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getEndsAt()),
                item.getTimezone(),
                Text.truncate(item.getSummary(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedLiquidityDigestView> toCappedLiquidityDigestViews(List<CappedLiquidityDigest> items) {
        List<CappedLiquidityDigestView> views = new ArrayList<>();
        for (CappedLiquidityDigest item : items) {
            views.add(toCappedLiquidityDigestView(item));
        }
        return views;
    }

    public static double sumCappedLiquidityDigestView(CappedLiquidityDigestView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return (double) parsedQuantity + (double) parsedEndsAt + parsedFloorValue;
    }
}
