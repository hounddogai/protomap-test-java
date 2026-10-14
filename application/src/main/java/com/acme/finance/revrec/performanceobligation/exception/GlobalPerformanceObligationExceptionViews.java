package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalPerformanceObligationExceptionViews {
    private GlobalPerformanceObligationExceptionViews() {}

    public static GlobalPerformanceObligationExceptionView toGlobalPerformanceObligationExceptionView(GlobalPerformanceObligationException item) {
        return new GlobalPerformanceObligationExceptionView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isArchived()),
                item.getTitle(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getChannel(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalPerformanceObligationExceptionView> toGlobalPerformanceObligationExceptionViews(List<GlobalPerformanceObligationException> items) {
        List<GlobalPerformanceObligationExceptionView> views = new ArrayList<>();
        for (GlobalPerformanceObligationException item : items) {
            views.add(toGlobalPerformanceObligationExceptionView(item));
        }
        return views;
    }

    public static double sumGlobalPerformanceObligationExceptionView(GlobalPerformanceObligationExceptionView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedDurationMinutes + (double) parsedCapacity + parsedTaxRate;
    }
}
