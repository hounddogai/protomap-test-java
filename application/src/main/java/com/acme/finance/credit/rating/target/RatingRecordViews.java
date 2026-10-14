package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingRecordViews {
    private RatingRecordViews() {}

    public static RatingRecordView toRatingRecordView(RatingRecord item) {
        return new RatingRecordView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getCountry(),
                Integer.toString(item.getQuantity()),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingRecordView> toRatingRecordViews(List<RatingRecord> items) {
        List<RatingRecordView> views = new ArrayList<>();
        for (RatingRecord item : items) {
            views.add(toRatingRecordView(item));
        }
        return views;
    }

    public static double sumRatingRecordView(RatingRecordView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedRatio + parsedAmount + (double) parsedQuantity;
    }
}
