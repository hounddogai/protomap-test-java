package com.acme.finance.spendctl.spendlimit.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitBaselineViews {
    private SpendLimitBaselineViews() {}

    public static SpendLimitBaselineView toSpendLimitBaselineView(SpendLimitBaseline item) {
        return new SpendLimitBaselineView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                String.valueOf(item.isActive()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitBaselineView> toSpendLimitBaselineViews(List<SpendLimitBaseline> items) {
        List<SpendLimitBaselineView> views = new ArrayList<>();
        for (SpendLimitBaseline item : items) {
            views.add(toSpendLimitBaselineView(item));
        }
        return views;
    }

    public static double sumSpendLimitBaselineView(SpendLimitBaselineView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedScore = Double.parseDouble(view.score());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedTenorDays + parsedScore + (double) parsedStartsAt;
    }
}
