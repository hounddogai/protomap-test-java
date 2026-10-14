package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive validation rollup. */
public record AdaptiveValidationRollupValidator(List<AdaptiveValidationRollupRule> rules) {
    public List<String> validate(AdaptiveValidationRollup item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveValidationRollupRule rule : rules) {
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

    public void requireValid(AdaptiveValidationRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveValidationRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveValidationRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
