package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a approval chain batch. */
public record ApprovalChainBatchValidator(List<ApprovalChainBatchRule> rules) {
    public List<String> validate(ApprovalChainBatch item) {
        List<String> problems = new ArrayList<>();
        for (ApprovalChainBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ApprovalChainBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ApprovalChainBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ApprovalChainBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
