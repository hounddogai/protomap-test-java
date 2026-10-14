package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted approval chain claim. */
public record WeightedApprovalChainClaimValidator(List<WeightedApprovalChainClaimRule> rules) {
    public List<String> validate(WeightedApprovalChainClaim item) {
        List<String> problems = new ArrayList<>();
        for (WeightedApprovalChainClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedApprovalChainClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedApprovalChainClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedApprovalChainClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
