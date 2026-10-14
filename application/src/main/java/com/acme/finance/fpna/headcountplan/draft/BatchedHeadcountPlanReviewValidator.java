package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched headcount plan review. */
public record BatchedHeadcountPlanReviewValidator(List<BatchedHeadcountPlanReviewRule> rules) {
    public List<String> validate(BatchedHeadcountPlanReview item) {
        List<String> problems = new ArrayList<>();
        for (BatchedHeadcountPlanReviewRule rule : rules) {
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

    public void requireValid(BatchedHeadcountPlanReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedHeadcountPlanReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedHeadcountPlanReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
