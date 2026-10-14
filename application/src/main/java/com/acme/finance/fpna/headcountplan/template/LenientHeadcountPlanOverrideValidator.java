package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient headcount plan override. */
public record LenientHeadcountPlanOverrideValidator(List<LenientHeadcountPlanOverrideRule> rules) {
    public List<String> validate(LenientHeadcountPlanOverride item) {
        List<String> problems = new ArrayList<>();
        for (LenientHeadcountPlanOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientHeadcountPlanOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientHeadcountPlanOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientHeadcountPlanOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
