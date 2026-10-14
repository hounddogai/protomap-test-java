package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a approval chain plan. */
public record ApprovalChainPlanValidator(List<ApprovalChainPlanRule> rules) {
    public List<String> validate(ApprovalChainPlan item) {
        List<String> problems = new ArrayList<>();
        for (ApprovalChainPlanRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ApprovalChainPlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ApprovalChainPlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ApprovalChainPlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
