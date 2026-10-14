package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling headcount plan override. */
public record RollingHeadcountPlanOverrideValidator(List<RollingHeadcountPlanOverrideRule> rules) {
    public List<String> validate(RollingHeadcountPlanOverride item) {
        List<String> problems = new ArrayList<>();
        for (RollingHeadcountPlanOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingHeadcountPlanOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingHeadcountPlanOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingHeadcountPlanOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
