package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureBudgetViews {
    private ExposureBudgetViews() {}

    public static ExposureBudgetView toExposureBudgetView(ExposureBudget item) {
        return new ExposureBudgetView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureBudgetView> toExposureBudgetViews(List<ExposureBudget> items) {
        List<ExposureBudgetView> views = new ArrayList<>();
        for (ExposureBudget item : items) {
            views.add(toExposureBudgetView(item));
        }
        return views;
    }

    public static double sumExposureBudgetView(ExposureBudgetView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedEndsAt + parsedFxRate + parsedWeight;
    }
}
