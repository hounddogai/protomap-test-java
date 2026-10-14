package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral adjustment. */
public record DeferralAdjustmentValidator(List<DeferralAdjustmentRule> rules) {
    public List<String> validate(DeferralAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (DeferralAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
