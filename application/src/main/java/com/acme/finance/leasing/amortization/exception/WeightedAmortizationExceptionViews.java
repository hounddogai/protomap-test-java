package com.acme.finance.leasing.amortization.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedAmortizationExceptionViews {
    private WeightedAmortizationExceptionViews() {}

    public static WeightedAmortizationExceptionView toWeightedAmortizationExceptionView(WeightedAmortizationException item) {
        return new WeightedAmortizationExceptionView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getOwnerId(), 80),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedAmortizationExceptionView> toWeightedAmortizationExceptionViews(List<WeightedAmortizationException> items) {
        List<WeightedAmortizationExceptionView> views = new ArrayList<>();
        for (WeightedAmortizationException item : items) {
            views.add(toWeightedAmortizationExceptionView(item));
        }
        return views;
    }

    public static double sumWeightedAmortizationExceptionView(WeightedAmortizationExceptionView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedBudget + parsedExposure + parsedFxRate;
    }
}
