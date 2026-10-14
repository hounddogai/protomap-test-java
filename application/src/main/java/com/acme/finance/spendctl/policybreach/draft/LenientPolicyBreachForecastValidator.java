package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient policy breach forecast. */
public record LenientPolicyBreachForecastValidator(List<LenientPolicyBreachForecastRule> rules) {
    public List<String> validate(LenientPolicyBreachForecast item) {
        List<String> problems = new ArrayList<>();
        for (LenientPolicyBreachForecastRule rule : rules) {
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

    public void requireValid(LenientPolicyBreachForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientPolicyBreachForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientPolicyBreachForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
