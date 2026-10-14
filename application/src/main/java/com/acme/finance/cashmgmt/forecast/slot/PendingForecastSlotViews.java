package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingForecastSlotViews {
    private PendingForecastSlotViews() {}

    public static PendingForecastSlotView toPendingForecastSlotView(PendingForecastSlot item) {
        return new PendingForecastSlotView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getSegment(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getBookingDate()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingForecastSlotView> toPendingForecastSlotViews(List<PendingForecastSlot> items) {
        List<PendingForecastSlotView> views = new ArrayList<>();
        for (PendingForecastSlot item : items) {
            views.add(toPendingForecastSlotView(item));
        }
        return views;
    }

    public static double sumPendingForecastSlotView(PendingForecastSlotView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedDiscount + (double) parsedGraceDays + (double) parsedLimit;
    }
}
