package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default headcount plan claim. */
public record DefaultHeadcountPlanClaimValidator(List<DefaultHeadcountPlanClaimRule> rules) {
    public List<String> validate(DefaultHeadcountPlanClaim item) {
        List<String> problems = new ArrayList<>();
        for (DefaultHeadcountPlanClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultHeadcountPlanClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultHeadcountPlanClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultHeadcountPlanClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
