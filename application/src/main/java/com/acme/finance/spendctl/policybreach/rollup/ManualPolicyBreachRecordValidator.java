package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual policy breach record. */
public record ManualPolicyBreachRecordValidator(List<ManualPolicyBreachRecordRule> rules) {
    public List<String> validate(ManualPolicyBreachRecord item) {
        List<String> problems = new ArrayList<>();
        for (ManualPolicyBreachRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualPolicyBreachRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualPolicyBreachRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualPolicyBreachRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
