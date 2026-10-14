package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackPerformanceObligationCycleViews {
    private FallbackPerformanceObligationCycleViews() {}

    public static FallbackPerformanceObligationCycleView toFallbackPerformanceObligationCycleView(FallbackPerformanceObligationCycle item) {
        return new FallbackPerformanceObligationCycleView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackPerformanceObligationCycleView> toFallbackPerformanceObligationCycleViews(List<FallbackPerformanceObligationCycle> items) {
        List<FallbackPerformanceObligationCycleView> views = new ArrayList<>();
        for (FallbackPerformanceObligationCycle item : items) {
            views.add(toFallbackPerformanceObligationCycleView(item));
        }
        return views;
    }

    public static double sumFallbackPerformanceObligationCycleView(FallbackPerformanceObligationCycleView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return (double) parsedCapacity + parsedAmount + parsedPrincipal;
    }
}
