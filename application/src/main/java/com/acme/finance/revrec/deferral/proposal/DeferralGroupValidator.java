package com.acme.finance.revrec.deferral.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral group. */
public record DeferralGroupValidator(List<DeferralGroupRule> rules) {
    public List<String> validate(DeferralGroup item) {
        List<String> problems = new ArrayList<>();
        for (DeferralGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
