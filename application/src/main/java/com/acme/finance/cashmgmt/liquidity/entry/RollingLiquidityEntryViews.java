package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingLiquidityEntryViews {
    private RollingLiquidityEntryViews() {}

    public static RollingLiquidityEntryView toRollingLiquidityEntryView(RollingLiquidityEntry item) {
        return new RollingLiquidityEntryView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getDescription(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getCapacity()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingLiquidityEntryView> toRollingLiquidityEntryViews(List<RollingLiquidityEntry> items) {
        List<RollingLiquidityEntryView> views = new ArrayList<>();
        for (RollingLiquidityEntry item : items) {
            views.add(toRollingLiquidityEntryView(item));
        }
        return views;
    }

    public static double sumRollingLiquidityEntryView(RollingLiquidityEntryView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedSequence + (double) parsedCapacity;
    }
}
