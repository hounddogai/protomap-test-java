package com.acme.finance.spendctl.spendlimit.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitProfileViews {
    private SpendLimitProfileViews() {}

    public static SpendLimitProfileView toSpendLimitProfileView(SpendLimitProfile item) {
        return new SpendLimitProfileView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getTimezone(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getStartsAt()),
                item.getUnit(),
                Text.truncate(item.getReviewer(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitProfileView> toSpendLimitProfileViews(List<SpendLimitProfile> items) {
        List<SpendLimitProfileView> views = new ArrayList<>();
        for (SpendLimitProfile item : items) {
            views.add(toSpendLimitProfileView(item));
        }
        return views;
    }

    public static double sumSpendLimitProfileView(SpendLimitProfileView view) {
        double parsedCost = Double.parseDouble(view.costText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedCost + (double) parsedAttempts + (double) parsedStartsAt;
    }
}
