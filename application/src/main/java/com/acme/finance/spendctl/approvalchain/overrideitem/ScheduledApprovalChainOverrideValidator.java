package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled approval chain override. */
public record ScheduledApprovalChainOverrideValidator(List<ScheduledApprovalChainOverrideRule> rules) {
    public List<String> validate(ScheduledApprovalChainOverride item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledApprovalChainOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledApprovalChainOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledApprovalChainOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledApprovalChainOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
