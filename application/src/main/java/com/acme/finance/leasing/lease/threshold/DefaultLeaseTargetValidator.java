package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default lease target. */
public record DefaultLeaseTargetValidator(List<DefaultLeaseTargetRule> rules) {
    public List<String> validate(DefaultLeaseTarget item) {
        List<String> problems = new ArrayList<>();
        for (DefaultLeaseTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultLeaseTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultLeaseTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultLeaseTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
