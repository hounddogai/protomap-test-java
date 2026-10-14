package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched approval chain assignment. */
public record BatchedApprovalChainAssignmentValidator(List<BatchedApprovalChainAssignmentRule> rules) {
    public List<String> validate(BatchedApprovalChainAssignment item) {
        List<String> problems = new ArrayList<>();
        for (BatchedApprovalChainAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedApprovalChainAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedApprovalChainAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedApprovalChainAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
