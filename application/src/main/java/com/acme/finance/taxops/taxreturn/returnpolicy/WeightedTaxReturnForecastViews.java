package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedTaxReturnForecastViews {
    private WeightedTaxReturnForecastViews() {}

    public static WeightedTaxReturnForecastView toWeightedTaxReturnForecastView(WeightedTaxReturnForecast item) {
        return new WeightedTaxReturnForecastView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getReviewer(),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedTaxReturnForecastView> toWeightedTaxReturnForecastViews(List<WeightedTaxReturnForecast> items) {
        List<WeightedTaxReturnForecastView> views = new ArrayList<>();
        for (WeightedTaxReturnForecast item : items) {
            views.add(toWeightedTaxReturnForecastView(item));
        }
        return views;
    }

    public static double sumWeightedTaxReturnForecastView(WeightedTaxReturnForecastView view) {
        double parsedWeight = Double.parseDouble(view.weightText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedWeight + parsedTaxRate + parsedInterestRate;
    }
}
