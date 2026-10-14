package com.acme.finance.fpna.driver.driverrule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackDriverBaselineViews {
    private FallbackDriverBaselineViews() {}

    public static FallbackDriverBaselineView toFallbackDriverBaselineView(FallbackDriverBaseline item) {
        return new FallbackDriverBaselineView(
                item.getCode(),
                item.getTitle(),
                item.getContactEmail(),
                Integer.toString(item.getBookingDate()),
                item.getCostCenter(),
                item.getLocale(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackDriverBaselineView> toFallbackDriverBaselineViews(List<FallbackDriverBaseline> items) {
        List<FallbackDriverBaselineView> views = new ArrayList<>();
        for (FallbackDriverBaseline item : items) {
            views.add(toFallbackDriverBaselineView(item));
        }
        return views;
    }

    public static double sumFallbackDriverBaselineView(FallbackDriverBaselineView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedBookingDate + (double) parsedPriority + parsedExposure;
    }
}
