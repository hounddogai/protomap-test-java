package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped approval chain checkpoint. */
public record CappedApprovalChainCheckpointValidator(List<CappedApprovalChainCheckpointRule> rules) {
    public List<String> validate(CappedApprovalChainCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (CappedApprovalChainCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedApprovalChainCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedApprovalChainCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedApprovalChainCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
