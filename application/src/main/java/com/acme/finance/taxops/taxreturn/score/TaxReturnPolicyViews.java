package com.acme.finance.taxops.taxreturn.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnPolicyViews {
    private TaxReturnPolicyViews() {}

    public static TaxReturnPolicyView toTaxReturnPolicyView(TaxReturnPolicy item) {
        return new TaxReturnPolicyView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isPinned()),
                item.getSegment(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnPolicyView> toTaxReturnPolicyViews(List<TaxReturnPolicy> items) {
        List<TaxReturnPolicyView> views = new ArrayList<>();
        for (TaxReturnPolicy item : items) {
            views.add(toTaxReturnPolicyView(item));
        }
        return views;
    }

    public static double sumTaxReturnPolicyView(TaxReturnPolicyView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedWeight + (double) parsedBookingDate;
    }
}
