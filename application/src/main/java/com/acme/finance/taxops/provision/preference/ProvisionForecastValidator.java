package com.acme.finance.taxops.provision.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision forecast. */
public record ProvisionForecastValidator(List<ProvisionForecastRule> rules) {
    public List<String> validate(ProvisionForecast item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
