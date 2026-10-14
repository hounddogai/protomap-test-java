package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationRollupViews {
    private PerformanceObligationRollupViews() {}

    public static PerformanceObligationRollupView toPerformanceObligationRollupView(PerformanceObligationRollup item) {
        return new PerformanceObligationRollupView(
                item.getCode(),
                item.getTitle(),
                item.getUnit(),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getFiscalPeriod(), 80),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationRollupView> toPerformanceObligationRollupViews(List<PerformanceObligationRollup> items) {
        List<PerformanceObligationRollupView> views = new ArrayList<>();
        for (PerformanceObligationRollup item : items) {
            views.add(toPerformanceObligationRollupView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationRollupView(PerformanceObligationRollupView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return parsedAmount + parsedWeight + (double) parsedBookingDate;
    }
}
