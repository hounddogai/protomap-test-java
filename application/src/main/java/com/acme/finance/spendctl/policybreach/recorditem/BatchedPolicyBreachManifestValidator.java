package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched policy breach manifest. */
public record BatchedPolicyBreachManifestValidator(List<BatchedPolicyBreachManifestRule> rules) {
    public List<String> validate(BatchedPolicyBreachManifest item) {
        List<String> problems = new ArrayList<>();
        for (BatchedPolicyBreachManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedPolicyBreachManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedPolicyBreachManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedPolicyBreachManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
