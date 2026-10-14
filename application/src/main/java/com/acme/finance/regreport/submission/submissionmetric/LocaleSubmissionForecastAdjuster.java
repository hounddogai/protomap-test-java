package com.acme.finance.regreport.submission.submissionmetric;

import java.util.Map;

public record LocaleSubmissionForecastAdjuster(Map<String, Double> factors) implements SubmissionForecastFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(SubmissionForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
