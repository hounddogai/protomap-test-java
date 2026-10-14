package com.acme.finance.fpna.headcountplan.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive headcount plan batch. */
public record AdaptiveHeadcountPlanBatchValidator(List<AdaptiveHeadcountPlanBatchRule> rules) {
    public List<String> validate(AdaptiveHeadcountPlanBatch item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveHeadcountPlanBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveHeadcountPlanBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveHeadcountPlanBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveHeadcountPlanBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
