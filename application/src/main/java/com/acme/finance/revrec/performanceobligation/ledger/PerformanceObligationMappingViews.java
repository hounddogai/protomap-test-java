package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationMappingViews {
    private PerformanceObligationMappingViews() {}

    public static PerformanceObligationMappingView toPerformanceObligationMappingView(PerformanceObligationMapping item) {
        return new PerformanceObligationMappingView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getSequence()),
                String.valueOf(item.isApproved()),
                item.getUnit(),
                item.getEntityCode(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getBookingDate()),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationMappingView> toPerformanceObligationMappingViews(List<PerformanceObligationMapping> items) {
        List<PerformanceObligationMappingView> views = new ArrayList<>();
        for (PerformanceObligationMapping item : items) {
            views.add(toPerformanceObligationMappingView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationMappingView(PerformanceObligationMappingView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return (double) parsedSequence + (double) parsedPriority + (double) parsedBookingDate;
    }
}
