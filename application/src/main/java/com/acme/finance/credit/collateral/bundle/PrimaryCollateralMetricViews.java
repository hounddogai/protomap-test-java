package com.acme.finance.credit.collateral.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryCollateralMetricViews {
    private PrimaryCollateralMetricViews() {}

    public static PrimaryCollateralMetricView toPrimaryCollateralMetricView(PrimaryCollateralMetric item) {
        return new PrimaryCollateralMetricView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getBatchSize()),
                item.getUnit(),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getSource(), 64),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryCollateralMetricView> toPrimaryCollateralMetricViews(List<PrimaryCollateralMetric> items) {
        List<PrimaryCollateralMetricView> views = new ArrayList<>();
        for (PrimaryCollateralMetric item : items) {
            views.add(toPrimaryCollateralMetricView(item));
        }
        return views;
    }

    public static double sumPrimaryCollateralMetricView(PrimaryCollateralMetricView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedWindowDays + parsedAmount + parsedBudget;
    }
}
