package com.acme.finance.fpna.headcountplan.defaultplanledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback headcount plan adjustment. */
public record FallbackHeadcountPlanAdjustmentValidator(List<FallbackHeadcountPlanAdjustmentRule> rules) {
    public List<String> validate(FallbackHeadcountPlanAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (FallbackHeadcountPlanAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackHeadcountPlanAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackHeadcountPlanAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackHeadcountPlanAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
