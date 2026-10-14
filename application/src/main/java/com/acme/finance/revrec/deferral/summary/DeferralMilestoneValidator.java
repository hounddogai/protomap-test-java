package com.acme.finance.revrec.deferral.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral milestone. */
public record DeferralMilestoneValidator(List<DeferralMilestoneRule> rules) {
    public List<String> validate(DeferralMilestone item) {
        List<String> problems = new ArrayList<>();
        for (DeferralMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
