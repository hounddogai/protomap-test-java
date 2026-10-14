package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingOverrideViews {
    private RatingOverrideViews() {}

    public static RatingOverrideView toRatingOverrideView(RatingOverride item) {
        return new RatingOverrideView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 80),
                item.getPhone(),
                String.valueOf(item.isApproved()),
                item.getCounterparty(),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getTenorDays()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingOverrideView> toRatingOverrideViews(List<RatingOverride> items) {
        List<RatingOverrideView> views = new ArrayList<>();
        for (RatingOverride item : items) {
            views.add(toRatingOverrideView(item));
        }
        return views;
    }

    public static double sumRatingOverrideView(RatingOverrideView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedSequence + parsedTaxRate + (double) parsedTenorDays;
    }
}
