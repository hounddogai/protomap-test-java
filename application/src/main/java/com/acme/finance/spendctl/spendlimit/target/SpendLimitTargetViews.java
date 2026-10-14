package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitTargetViews {
    private SpendLimitTargetViews() {}

    public static SpendLimitTargetView toSpendLimitTargetView(SpendLimitTarget item) {
        return new SpendLimitTargetView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getSequence()),
                item.getName(),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitTargetView> toSpendLimitTargetViews(List<SpendLimitTarget> items) {
        List<SpendLimitTargetView> views = new ArrayList<>();
        for (SpendLimitTarget item : items) {
            views.add(toSpendLimitTargetView(item));
        }
        return views;
    }

    public static double sumSpendLimitTargetView(SpendLimitTargetView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedFloorValue + (double) parsedLimit + (double) parsedSequence;
    }
}
