package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered approval chain estimate. */
public record TieredApprovalChainEstimateValidator(List<TieredApprovalChainEstimateRule> rules) {
    public List<String> validate(TieredApprovalChainEstimate item) {
        List<String> problems = new ArrayList<>();
        for (TieredApprovalChainEstimateRule rule : rules) {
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

    public void requireValid(TieredApprovalChainEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredApprovalChainEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredApprovalChainEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
