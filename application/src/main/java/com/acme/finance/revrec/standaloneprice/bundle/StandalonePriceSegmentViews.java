package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceSegmentViews {
    private StandalonePriceSegmentViews() {}

    public static StandalonePriceSegmentView toStandalonePriceSegmentView(StandalonePriceSegment item) {
        return new StandalonePriceSegmentView(
                item.getCode(),
                item.getName(),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceSegmentView> toStandalonePriceSegmentViews(List<StandalonePriceSegment> items) {
        List<StandalonePriceSegmentView> views = new ArrayList<>();
        for (StandalonePriceSegment item : items) {
            views.add(toStandalonePriceSegmentView(item));
        }
        return views;
    }

    public static double sumStandalonePriceSegmentView(StandalonePriceSegmentView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedInterestRate + (double) parsedStartsAt + parsedDiscount;
    }
}
