package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a withholding policy. */
public record WithholdingPolicyValidator(List<WithholdingPolicyRule> rules) {
    public List<String> validate(WithholdingPolicy item) {
        List<String> problems = new ArrayList<>();
        for (WithholdingPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WithholdingPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WithholdingPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WithholdingPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
