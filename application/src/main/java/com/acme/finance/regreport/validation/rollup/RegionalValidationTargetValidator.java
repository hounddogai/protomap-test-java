package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional validation target. */
public record RegionalValidationTargetValidator(List<RegionalValidationTargetRule> rules) {
    public List<String> validate(RegionalValidationTarget item) {
        List<String> problems = new ArrayList<>();
        for (RegionalValidationTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalValidationTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalValidationTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalValidationTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
