package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default commitment forecast. */
public record DefaultCommitmentForecastValidator(List<DefaultCommitmentForecastRule> rules) {
    public List<String> validate(DefaultCommitmentForecast item) {
        List<String> problems = new ArrayList<>();
        for (DefaultCommitmentForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultCommitmentForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultCommitmentForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultCommitmentForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
