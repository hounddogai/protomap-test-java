package com.acme.finance.cashmgmt.pool.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolMappingViews {
    private PoolMappingViews() {}

    public static PoolMappingView toPoolMappingView(PoolMapping item) {
        return new PoolMappingView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getCounterparty(),
                Integer.toString(item.getDurationMinutes()),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolMappingView> toPoolMappingViews(List<PoolMapping> items) {
        List<PoolMappingView> views = new ArrayList<>();
        for (PoolMapping item : items) {
            views.add(toPoolMappingView(item));
        }
        return views;
    }

    public static double sumPoolMappingView(PoolMappingView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedDurationMinutes;
    }
}
