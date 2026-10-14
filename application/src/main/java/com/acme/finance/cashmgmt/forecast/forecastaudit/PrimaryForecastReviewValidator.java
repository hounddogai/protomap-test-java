package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary forecast review. */
public record PrimaryForecastReviewValidator(List<PrimaryForecastReviewRule> rules) {
    public List<String> validate(PrimaryForecastReview item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryForecastReviewRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(PrimaryForecastReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryForecastReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryForecastReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
