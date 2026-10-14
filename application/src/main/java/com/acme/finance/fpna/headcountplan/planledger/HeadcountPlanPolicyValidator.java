package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a headcount plan policy. */
public record HeadcountPlanPolicyValidator(List<HeadcountPlanPolicyRule> rules) {
    public List<String> validate(HeadcountPlanPolicy item) {
        List<String> problems = new ArrayList<>();
        for (HeadcountPlanPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(HeadcountPlanPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<HeadcountPlanPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (HeadcountPlanPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
