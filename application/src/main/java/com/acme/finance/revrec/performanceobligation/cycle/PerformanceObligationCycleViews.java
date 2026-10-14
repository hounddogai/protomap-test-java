package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationCycleViews {
    private PerformanceObligationCycleViews() {}

    public static PerformanceObligationCycleView toPerformanceObligationCycleView(PerformanceObligationCycle item) {
        return new PerformanceObligationCycleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Text.truncate(item.getCurrency(), 64),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getDescription(), 40),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationCycleView> toPerformanceObligationCycleViews(List<PerformanceObligationCycle> items) {
        List<PerformanceObligationCycleView> views = new ArrayList<>();
        for (PerformanceObligationCycle item : items) {
            views.add(toPerformanceObligationCycleView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationCycleView(PerformanceObligationCycleView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedWeight;
    }
}
