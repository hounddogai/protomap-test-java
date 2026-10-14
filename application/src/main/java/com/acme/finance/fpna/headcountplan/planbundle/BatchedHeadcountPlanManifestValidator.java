package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched headcount plan manifest. */
public record BatchedHeadcountPlanManifestValidator(List<BatchedHeadcountPlanManifestRule> rules) {
    public List<String> validate(BatchedHeadcountPlanManifest item) {
        List<String> problems = new ArrayList<>();
        for (BatchedHeadcountPlanManifestRule rule : rules) {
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

    public void requireValid(BatchedHeadcountPlanManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedHeadcountPlanManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedHeadcountPlanManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
