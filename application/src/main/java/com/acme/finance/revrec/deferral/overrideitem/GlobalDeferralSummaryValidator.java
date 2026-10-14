package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global deferral summary. */
public record GlobalDeferralSummaryValidator(List<GlobalDeferralSummaryRule> rules) {
    public List<String> validate(GlobalDeferralSummary item) {
        List<String> problems = new ArrayList<>();
        for (GlobalDeferralSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalDeferralSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalDeferralSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalDeferralSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
