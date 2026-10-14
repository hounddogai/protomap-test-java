package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceScheduleViews {
    private StandalonePriceScheduleViews() {}

    public static StandalonePriceScheduleView toStandalonePriceScheduleView(StandalonePriceSchedule item) {
        return new StandalonePriceScheduleView(
                item.getCode(),
                item.getTitle(),
                item.getInvoiceRef(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceScheduleView> toStandalonePriceScheduleViews(List<StandalonePriceSchedule> items) {
        List<StandalonePriceScheduleView> views = new ArrayList<>();
        for (StandalonePriceSchedule item : items) {
            views.add(toStandalonePriceScheduleView(item));
        }
        return views;
    }

    public static double sumStandalonePriceScheduleView(StandalonePriceScheduleView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedSequence + parsedMinimum;
    }
}
