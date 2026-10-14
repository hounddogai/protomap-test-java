package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a approval chain budget. */
public record ApprovalChainBudgetValidator(List<ApprovalChainBudgetRule> rules) {
    public List<String> validate(ApprovalChainBudget item) {
        List<String> problems = new ArrayList<>();
        for (ApprovalChainBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ApprovalChainBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ApprovalChainBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ApprovalChainBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
