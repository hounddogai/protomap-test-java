package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a approval chain cycle. */
public record ApprovalChainCycleValidator(List<ApprovalChainCycleRule> rules) {
    public List<String> validate(ApprovalChainCycle item) {
        List<String> problems = new ArrayList<>();
        for (ApprovalChainCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ApprovalChainCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ApprovalChainCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ApprovalChainCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
