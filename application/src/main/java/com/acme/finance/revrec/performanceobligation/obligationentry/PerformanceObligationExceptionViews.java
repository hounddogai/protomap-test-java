package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationExceptionViews {
    private PerformanceObligationExceptionViews() {}

    public static PerformanceObligationExceptionView toPerformanceObligationExceptionView(PerformanceObligationException item) {
        return new PerformanceObligationExceptionView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getCurrency(),
                Integer.toString(item.getRetries()),
                item.getLocale(),
                Text.truncate(item.getSource(), 120),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getExpiresAt()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationExceptionView> toPerformanceObligationExceptionViews(List<PerformanceObligationException> items) {
        List<PerformanceObligationExceptionView> views = new ArrayList<>();
        for (PerformanceObligationException item : items) {
            views.add(toPerformanceObligationExceptionView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationExceptionView(PerformanceObligationExceptionView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedRetries = Integer.parseInt(view.retriesText());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return parsedFloorValue + (double) parsedRetries + (double) parsedValueDate;
    }
}
