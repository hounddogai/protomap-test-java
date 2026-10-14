package com.acme.finance.regreport.validation.validationrequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional validation variance. */
public record RegionalValidationVarianceValidator(List<RegionalValidationVarianceRule> rules) {
    public List<String> validate(RegionalValidationVariance item) {
        List<String> problems = new ArrayList<>();
        for (RegionalValidationVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalValidationVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalValidationVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalValidationVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
