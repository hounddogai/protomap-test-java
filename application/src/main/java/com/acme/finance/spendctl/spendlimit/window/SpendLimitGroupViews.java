package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitGroupViews {
    private SpendLimitGroupViews() {}

    public static SpendLimitGroupView toSpendLimitGroupView(SpendLimitGroup item) {
        return new SpendLimitGroupView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getLimit()),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitGroupView> toSpendLimitGroupViews(List<SpendLimitGroup> items) {
        List<SpendLimitGroupView> views = new ArrayList<>();
        for (SpendLimitGroup item : items) {
            views.add(toSpendLimitGroupView(item));
        }
        return views;
    }

    public static double sumSpendLimitGroupView(SpendLimitGroupView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        double parsedScore = Double.parseDouble(view.score());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedInterestRate + parsedScore + (double) parsedLimit;
    }
}
