package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedSpendLimitWindowViews {
    private WeightedSpendLimitWindowViews() {}

    public static WeightedSpendLimitWindowView toWeightedSpendLimitWindowView(WeightedSpendLimitWindow item) {
        return new WeightedSpendLimitWindowView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                item.getLedgerCode(),
                Integer.toString(item.getExpiresAt()),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedSpendLimitWindowView> toWeightedSpendLimitWindowViews(List<WeightedSpendLimitWindow> items) {
        List<WeightedSpendLimitWindowView> views = new ArrayList<>();
        for (WeightedSpendLimitWindow item : items) {
            views.add(toWeightedSpendLimitWindowView(item));
        }
        return views;
    }

    public static double sumWeightedSpendLimitWindowView(WeightedSpendLimitWindowView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return (double) parsedExpiresAt;
    }
}
