package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary headcount plan estimate. */
public record PrimaryHeadcountPlanEstimateValidator(List<PrimaryHeadcountPlanEstimateRule> rules) {
    public List<String> validate(PrimaryHeadcountPlanEstimate item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryHeadcountPlanEstimateRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(PrimaryHeadcountPlanEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryHeadcountPlanEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryHeadcountPlanEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
