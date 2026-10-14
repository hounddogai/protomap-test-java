package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackAmortizationMappingViews {
    private FallbackAmortizationMappingViews() {}

    public static FallbackAmortizationMappingView toFallbackAmortizationMappingView(FallbackAmortizationMapping item) {
        return new FallbackAmortizationMappingView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getBookingDate()),
                item.getUnit(),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackAmortizationMappingView> toFallbackAmortizationMappingViews(List<FallbackAmortizationMapping> items) {
        List<FallbackAmortizationMappingView> views = new ArrayList<>();
        for (FallbackAmortizationMapping item : items) {
            views.add(toFallbackAmortizationMappingView(item));
        }
        return views;
    }

    public static double sumFallbackAmortizationMappingView(FallbackAmortizationMappingView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedBookingDate + (double) parsedEndsAt + parsedMargin;
    }
}
