package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped approval chain summary. */
public record CappedApprovalChainSummaryValidator(List<CappedApprovalChainSummaryRule> rules) {
    public List<String> validate(CappedApprovalChainSummary item) {
        List<String> problems = new ArrayList<>();
        for (CappedApprovalChainSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedApprovalChainSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedApprovalChainSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedApprovalChainSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
