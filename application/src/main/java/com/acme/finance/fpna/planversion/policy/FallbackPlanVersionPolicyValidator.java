package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback plan version policy. */
public record FallbackPlanVersionPolicyValidator(List<FallbackPlanVersionPolicyRule> rules) {
    public List<String> validate(FallbackPlanVersionPolicy item) {
        List<String> problems = new ArrayList<>();
        for (FallbackPlanVersionPolicyRule rule : rules) {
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

    public void requireValid(FallbackPlanVersionPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackPlanVersionPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackPlanVersionPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
