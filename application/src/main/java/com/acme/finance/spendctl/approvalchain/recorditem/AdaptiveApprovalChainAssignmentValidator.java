package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive approval chain assignment. */
public record AdaptiveApprovalChainAssignmentValidator(List<AdaptiveApprovalChainAssignmentRule> rules) {
    public List<String> validate(AdaptiveApprovalChainAssignment item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveApprovalChainAssignmentRule rule : rules) {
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

    public void requireValid(AdaptiveApprovalChainAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveApprovalChainAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveApprovalChainAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
