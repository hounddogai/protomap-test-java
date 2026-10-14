package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy approval chain segment. */
public record LegacyApprovalChainSegmentValidator(List<LegacyApprovalChainSegmentRule> rules) {
    public List<String> validate(LegacyApprovalChainSegment item) {
        List<String> problems = new ArrayList<>();
        for (LegacyApprovalChainSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyApprovalChainSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyApprovalChainSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyApprovalChainSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
