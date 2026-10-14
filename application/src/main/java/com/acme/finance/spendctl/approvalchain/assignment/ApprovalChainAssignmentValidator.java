package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a approval chain assignment. */
public record ApprovalChainAssignmentValidator(List<ApprovalChainAssignmentRule> rules) {
    public List<String> validate(ApprovalChainAssignment item) {
        List<String> problems = new ArrayList<>();
        for (ApprovalChainAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ApprovalChainAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ApprovalChainAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ApprovalChainAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
