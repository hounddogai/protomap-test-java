package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedValidationMetricViews {
    private WeightedValidationMetricViews() {}

    public static WeightedValidationMetricView toWeightedValidationMetricView(WeightedValidationMetric item) {
        return new WeightedValidationMetricView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getFiscalPeriod(),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getUnit(), 120),
                item.getCounterparty(),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedValidationMetricView> toWeightedValidationMetricViews(List<WeightedValidationMetric> items) {
        List<WeightedValidationMetricView> views = new ArrayList<>();
        for (WeightedValidationMetric item : items) {
            views.add(toWeightedValidationMetricView(item));
        }
        return views;
    }

    public static double sumWeightedValidationMetricView(WeightedValidationMetricView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedStartsAt + (double) parsedAttempts;
    }
}
