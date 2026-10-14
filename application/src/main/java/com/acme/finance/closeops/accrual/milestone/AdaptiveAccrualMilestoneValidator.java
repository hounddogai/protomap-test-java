package com.acme.finance.closeops.accrual.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive accrual milestone. */
public record AdaptiveAccrualMilestoneValidator(List<AdaptiveAccrualMilestoneRule> rules) {
    public List<String> validate(AdaptiveAccrualMilestone item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveAccrualMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveAccrualMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveAccrualMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveAccrualMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
