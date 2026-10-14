package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped deferral milestone. */
public record CappedDeferralMilestoneValidator(List<CappedDeferralMilestoneRule> rules) {
    public List<String> validate(CappedDeferralMilestone item) {
        List<String> problems = new ArrayList<>();
        for (CappedDeferralMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedDeferralMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedDeferralMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedDeferralMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
