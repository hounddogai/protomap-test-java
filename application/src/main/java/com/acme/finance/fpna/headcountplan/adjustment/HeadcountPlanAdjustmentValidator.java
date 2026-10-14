package com.acme.finance.fpna.headcountplan.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a headcount plan adjustment. */
public record HeadcountPlanAdjustmentValidator(List<HeadcountPlanAdjustmentRule> rules) {
    public List<String> validate(HeadcountPlanAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (HeadcountPlanAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(HeadcountPlanAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<HeadcountPlanAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (HeadcountPlanAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
