package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral override. */
public record DeferralOverrideValidator(List<DeferralOverrideRule> rules) {
    public List<String> validate(DeferralOverride item) {
        List<String> problems = new ArrayList<>();
        for (DeferralOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
