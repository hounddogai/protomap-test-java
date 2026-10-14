package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default spend limit forecast. */
public record DefaultSpendLimitForecastValidator(List<DefaultSpendLimitForecastRule> rules) {
    public List<String> validate(DefaultSpendLimitForecast item) {
        List<String> problems = new ArrayList<>();
        for (DefaultSpendLimitForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultSpendLimitForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultSpendLimitForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultSpendLimitForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
