package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled headcount plan override. */
public record ScheduledHeadcountPlanOverrideValidator(List<ScheduledHeadcountPlanOverrideRule> rules) {
    public List<String> validate(ScheduledHeadcountPlanOverride item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledHeadcountPlanOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledHeadcountPlanOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledHeadcountPlanOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledHeadcountPlanOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
