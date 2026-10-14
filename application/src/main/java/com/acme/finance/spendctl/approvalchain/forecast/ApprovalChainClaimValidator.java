package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a approval chain claim. */
public record ApprovalChainClaimValidator(List<ApprovalChainClaimRule> rules) {
    public List<String> validate(ApprovalChainClaim item) {
        List<String> problems = new ArrayList<>();
        for (ApprovalChainClaimRule rule : rules) {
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

    public void requireValid(ApprovalChainClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ApprovalChainClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ApprovalChainClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
