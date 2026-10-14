package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationEstimateViews {
    private AllocationEstimateViews() {}

    public static AllocationEstimateView toAllocationEstimateView(AllocationEstimate item) {
        return new AllocationEstimateView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getCounterparty(), 80),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationEstimateView> toAllocationEstimateViews(List<AllocationEstimate> items) {
        List<AllocationEstimateView> views = new ArrayList<>();
        for (AllocationEstimate item : items) {
            views.add(toAllocationEstimateView(item));
        }
        return views;
    }

    public static double sumAllocationEstimateView(AllocationEstimateView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedBookingDate + parsedFxRate + (double) parsedExpiresAt;
    }
}
