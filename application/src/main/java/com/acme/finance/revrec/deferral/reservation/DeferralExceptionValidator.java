package com.acme.finance.revrec.deferral.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral exception. */
public record DeferralExceptionValidator(List<DeferralExceptionRule> rules) {
    public List<String> validate(DeferralException item) {
        List<String> problems = new ArrayList<>();
        for (DeferralExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
