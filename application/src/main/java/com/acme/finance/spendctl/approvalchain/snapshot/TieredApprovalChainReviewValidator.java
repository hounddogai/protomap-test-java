package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered approval chain review. */
public record TieredApprovalChainReviewValidator(List<TieredApprovalChainReviewRule> rules) {
    public List<String> validate(TieredApprovalChainReview item) {
        List<String> problems = new ArrayList<>();
        for (TieredApprovalChainReviewRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredApprovalChainReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredApprovalChainReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredApprovalChainReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
