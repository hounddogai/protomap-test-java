package com.acme.finance.fpna.headcountplan.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a headcount plan tier. */
public record HeadcountPlanTierValidator(List<HeadcountPlanTierRule> rules) {
    public List<String> validate(HeadcountPlanTier item) {
        List<String> problems = new ArrayList<>();
        for (HeadcountPlanTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(HeadcountPlanTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<HeadcountPlanTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (HeadcountPlanTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
