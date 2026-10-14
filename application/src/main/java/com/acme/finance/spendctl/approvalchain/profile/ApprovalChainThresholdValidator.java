package com.acme.finance.spendctl.approvalchain.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a approval chain threshold. */
public record ApprovalChainThresholdValidator(List<ApprovalChainThresholdRule> rules) {
    public List<String> validate(ApprovalChainThreshold item) {
        List<String> problems = new ArrayList<>();
        for (ApprovalChainThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ApprovalChainThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ApprovalChainThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ApprovalChainThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
