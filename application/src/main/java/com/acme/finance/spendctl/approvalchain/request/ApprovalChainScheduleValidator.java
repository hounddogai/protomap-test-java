package com.acme.finance.spendctl.approvalchain.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a approval chain schedule. */
public record ApprovalChainScheduleValidator(List<ApprovalChainScheduleRule> rules) {
    public List<String> validate(ApprovalChainSchedule item) {
        List<String> problems = new ArrayList<>();
        for (ApprovalChainScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ApprovalChainSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ApprovalChainSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ApprovalChainSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
