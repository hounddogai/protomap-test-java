package com.acme.finance.spendctl.approvalchain.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a approval chain segment. */
public record ApprovalChainSegmentValidator(List<ApprovalChainSegmentRule> rules) {
    public List<String> validate(ApprovalChainSegment item) {
        List<String> problems = new ArrayList<>();
        for (ApprovalChainSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ApprovalChainSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ApprovalChainSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ApprovalChainSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
