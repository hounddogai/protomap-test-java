package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryRatingWindowViews {
    private PrimaryRatingWindowViews() {}

    public static PrimaryRatingWindowView toPrimaryRatingWindowView(PrimaryRatingWindow item) {
        return new PrimaryRatingWindowView(
                item.getCode(),
                item.getName(),
                item.getEntityCode(),
                item.getLocale(),
                item.getPhone(),
                item.getCostCenter(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryRatingWindowView> toPrimaryRatingWindowViews(List<PrimaryRatingWindow> items) {
        List<PrimaryRatingWindowView> views = new ArrayList<>();
        for (PrimaryRatingWindow item : items) {
            views.add(toPrimaryRatingWindowView(item));
        }
        return views;
    }

    public static double sumPrimaryRatingWindowView(PrimaryRatingWindowView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedQuantity;
    }
}
