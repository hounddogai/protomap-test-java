package com.acme.finance.fpna.planversion.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary plan version digest. */
public record PrimaryPlanVersionDigestValidator(List<PrimaryPlanVersionDigestRule> rules) {
    public List<String> validate(PrimaryPlanVersionDigest item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryPlanVersionDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryPlanVersionDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryPlanVersionDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryPlanVersionDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
