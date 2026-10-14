package com.acme.finance.credit.rating.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient rating forecast. */
public record LenientRatingForecastValidator(List<LenientRatingForecastRule> rules) {
    public List<String> validate(LenientRatingForecast item) {
        List<String> problems = new ArrayList<>();
        for (LenientRatingForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientRatingForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientRatingForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientRatingForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
