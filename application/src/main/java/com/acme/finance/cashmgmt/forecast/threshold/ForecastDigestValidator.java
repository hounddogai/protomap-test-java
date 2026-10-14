package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a forecast digest. */
public record ForecastDigestValidator(List<ForecastDigestRule> rules) {
    public List<String> validate(ForecastDigest item) {
        List<String> problems = new ArrayList<>();
        for (ForecastDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ForecastDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ForecastDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ForecastDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
