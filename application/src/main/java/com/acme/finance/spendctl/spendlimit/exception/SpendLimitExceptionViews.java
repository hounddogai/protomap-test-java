package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitExceptionViews {
    private SpendLimitExceptionViews() {}

    public static SpendLimitExceptionView toSpendLimitExceptionView(SpendLimitException item) {
        return new SpendLimitExceptionView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getCostCenter(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getUpdatedAt()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitExceptionView> toSpendLimitExceptionViews(List<SpendLimitException> items) {
        List<SpendLimitExceptionView> views = new ArrayList<>();
        for (SpendLimitException item : items) {
            views.add(toSpendLimitExceptionView(item));
        }
        return views;
    }

    public static double sumSpendLimitExceptionView(SpendLimitExceptionView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedQuantity + parsedCeiling + parsedThreshold;
    }
}
