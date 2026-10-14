package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary approval chain assignment. */
public record PrimaryApprovalChainAssignmentValidator(List<PrimaryApprovalChainAssignmentRule> rules) {
    public List<String> validate(PrimaryApprovalChainAssignment item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryApprovalChainAssignmentRule rule : rules) {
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

    public void requireValid(PrimaryApprovalChainAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryApprovalChainAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryApprovalChainAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
