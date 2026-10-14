package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedCovenantCycleViews {
    private CappedCovenantCycleViews() {}

    public static CappedCovenantCycleView toCappedCovenantCycleView(CappedCovenantCycle item) {
        return new CappedCovenantCycleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getDurationMinutes()),
                item.getSummary(),
                Text.truncate(item.getLocale(), 40),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedCovenantCycleView> toCappedCovenantCycleViews(List<CappedCovenantCycle> items) {
        List<CappedCovenantCycleView> views = new ArrayList<>();
        for (CappedCovenantCycle item : items) {
            views.add(toCappedCovenantCycleView(item));
        }
        return views;
    }

    public static double sumCappedCovenantCycleView(CappedCovenantCycleView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedCreatedAt + (double) parsedDurationMinutes + (double) parsedRetries;
    }
}
