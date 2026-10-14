package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling tax return group. */
public record RollingTaxReturnGroupValidator(List<RollingTaxReturnGroupRule> rules) {
    public List<String> validate(RollingTaxReturnGroup item) {
        List<String> problems = new ArrayList<>();
        for (RollingTaxReturnGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingTaxReturnGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingTaxReturnGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingTaxReturnGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
