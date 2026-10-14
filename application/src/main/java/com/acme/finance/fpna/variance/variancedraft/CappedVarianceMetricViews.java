package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedVarianceMetricViews {
    private CappedVarianceMetricViews() {}

    public static CappedVarianceMetricView toCappedVarianceMetricView(CappedVarianceMetric item) {
        return new CappedVarianceMetricView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Text.truncate(item.getOwnerId(), 40),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedVarianceMetricView> toCappedVarianceMetricViews(List<CappedVarianceMetric> items) {
        List<CappedVarianceMetricView> views = new ArrayList<>();
        for (CappedVarianceMetric item : items) {
            views.add(toCappedVarianceMetricView(item));
        }
        return views;
    }

    public static double sumCappedVarianceMetricView(CappedVarianceMetricView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return (double) parsedQuantity + parsedBudget;
    }
}
