package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackPerformanceObligationGroupViews {
    private FallbackPerformanceObligationGroupViews() {}

    public static FallbackPerformanceObligationGroupView toFallbackPerformanceObligationGroupView(FallbackPerformanceObligationGroup item) {
        return new FallbackPerformanceObligationGroupView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                item.getDescription(),
                item.getUnit(),
                item.getInvoiceRef(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackPerformanceObligationGroupView> toFallbackPerformanceObligationGroupViews(List<FallbackPerformanceObligationGroup> items) {
        List<FallbackPerformanceObligationGroupView> views = new ArrayList<>();
        for (FallbackPerformanceObligationGroup item : items) {
            views.add(toFallbackPerformanceObligationGroupView(item));
        }
        return views;
    }

    public static double sumFallbackPerformanceObligationGroupView(FallbackPerformanceObligationGroupView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
