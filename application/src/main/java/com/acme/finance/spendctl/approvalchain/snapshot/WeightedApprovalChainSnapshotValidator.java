package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted approval chain snapshot. */
public record WeightedApprovalChainSnapshotValidator(List<WeightedApprovalChainSnapshotRule> rules) {
    public List<String> validate(WeightedApprovalChainSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (WeightedApprovalChainSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedApprovalChainSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedApprovalChainSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedApprovalChainSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
