package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePricePolicyViews {
    private StandalonePricePolicyViews() {}

    public static StandalonePricePolicyView toStandalonePricePolicyView(StandalonePricePolicy item) {
        return new StandalonePricePolicyView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                item.getNotes(),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePricePolicyView> toStandalonePricePolicyViews(List<StandalonePricePolicy> items) {
        List<StandalonePricePolicyView> views = new ArrayList<>();
        for (StandalonePricePolicy item : items) {
            views.add(toStandalonePricePolicyView(item));
        }
        return views;
    }

    public static double sumStandalonePricePolicyView(StandalonePricePolicyView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        return (double) parsedBookingDate + (double) parsedWindowDays;
    }
}
