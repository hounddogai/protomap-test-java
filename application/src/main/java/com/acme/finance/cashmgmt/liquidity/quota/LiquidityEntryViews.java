package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityEntryViews {
    private LiquidityEntryViews() {}

    public static LiquidityEntryView toLiquidityEntryView(LiquidityEntry item) {
        return new LiquidityEntryView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getCurrency(),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityEntryView> toLiquidityEntryViews(List<LiquidityEntry> items) {
        List<LiquidityEntryView> views = new ArrayList<>();
        for (LiquidityEntry item : items) {
            views.add(toLiquidityEntryView(item));
        }
        return views;
    }

    public static double sumLiquidityEntryView(LiquidityEntryView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedWeight + (double) parsedEndsAt;
    }
}
