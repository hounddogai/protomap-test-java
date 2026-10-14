package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackPerformanceObligationExceptionViews {
    private FallbackPerformanceObligationExceptionViews() {}

    public static FallbackPerformanceObligationExceptionView toFallbackPerformanceObligationExceptionView(FallbackPerformanceObligationException item) {
        return new FallbackPerformanceObligationExceptionView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackPerformanceObligationExceptionView> toFallbackPerformanceObligationExceptionViews(List<FallbackPerformanceObligationException> items) {
        List<FallbackPerformanceObligationExceptionView> views = new ArrayList<>();
        for (FallbackPerformanceObligationException item : items) {
            views.add(toFallbackPerformanceObligationExceptionView(item));
        }
        return views;
    }

    public static double sumFallbackPerformanceObligationExceptionView(FallbackPerformanceObligationExceptionView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return (double) parsedPriority + parsedPrincipal + parsedTaxRate;
    }
}
