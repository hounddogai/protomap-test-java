package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback headcount plan summary. */
public record FallbackHeadcountPlanSummaryValidator(List<FallbackHeadcountPlanSummaryRule> rules) {
    public List<String> validate(FallbackHeadcountPlanSummary item) {
        List<String> problems = new ArrayList<>();
        for (FallbackHeadcountPlanSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackHeadcountPlanSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackHeadcountPlanSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackHeadcountPlanSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
