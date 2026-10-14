package com.acme.finance.regreport.validation.validationrequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a validation allocation. */
public record ValidationAllocationValidator(List<ValidationAllocationRule> rules) {
    public List<String> validate(ValidationAllocation item) {
        List<String> problems = new ArrayList<>();
        for (ValidationAllocationRule rule : rules) {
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

    public void requireValid(ValidationAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ValidationAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ValidationAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
