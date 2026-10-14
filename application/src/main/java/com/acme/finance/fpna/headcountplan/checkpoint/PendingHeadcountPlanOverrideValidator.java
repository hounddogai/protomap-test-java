package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending headcount plan override. */
public record PendingHeadcountPlanOverrideValidator(List<PendingHeadcountPlanOverrideRule> rules) {
    public List<String> validate(PendingHeadcountPlanOverride item) {
        List<String> problems = new ArrayList<>();
        for (PendingHeadcountPlanOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingHeadcountPlanOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingHeadcountPlanOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingHeadcountPlanOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
