package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingEliminationRollupViews {
    private RollingEliminationRollupViews() {}

    public static RollingEliminationRollupView toRollingEliminationRollupView(RollingEliminationRollup item) {
        return new RollingEliminationRollupView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getValueDate()),
                item.getChecksum(),
                item.getCountry(),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingEliminationRollupView> toRollingEliminationRollupViews(List<RollingEliminationRollup> items) {
        List<RollingEliminationRollupView> views = new ArrayList<>();
        for (RollingEliminationRollup item : items) {
            views.add(toRollingEliminationRollupView(item));
        }
        return views;
    }

    public static double sumRollingEliminationRollupView(RollingEliminationRollupView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return (double) parsedDurationMinutes + (double) parsedValueDate + (double) parsedRetries;
    }
}
