package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive plan version rule. */
public record AdaptivePlanVersionRuleValidator(List<AdaptivePlanVersionRuleRule> rules) {
    public List<String> validate(AdaptivePlanVersionRule item) {
        List<String> problems = new ArrayList<>();
        for (AdaptivePlanVersionRuleRule rule : rules) {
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

    public void requireValid(AdaptivePlanVersionRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptivePlanVersionRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptivePlanVersionRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
