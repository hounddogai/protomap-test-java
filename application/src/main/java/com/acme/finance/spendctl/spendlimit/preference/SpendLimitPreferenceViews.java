package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitPreferenceViews {
    private SpendLimitPreferenceViews() {}

    public static SpendLimitPreferenceView toSpendLimitPreferenceView(SpendLimitPreference item) {
        return new SpendLimitPreferenceView(
                item.getCode(),
                item.getTitle(),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getSummary(),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getCategory(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitPreferenceView> toSpendLimitPreferenceViews(List<SpendLimitPreference> items) {
        List<SpendLimitPreferenceView> views = new ArrayList<>();
        for (SpendLimitPreference item : items) {
            views.add(toSpendLimitPreferenceView(item));
        }
        return views;
    }

    public static double sumSpendLimitPreferenceView(SpendLimitPreferenceView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedMargin + (double) parsedTenorDays + parsedDiscount;
    }
}
