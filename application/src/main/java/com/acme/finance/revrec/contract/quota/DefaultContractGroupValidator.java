package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default contract group. */
public record DefaultContractGroupValidator(List<DefaultContractGroupRule> rules) {
    public List<String> validate(DefaultContractGroup item) {
        List<String> problems = new ArrayList<>();
        for (DefaultContractGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultContractGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultContractGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultContractGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
