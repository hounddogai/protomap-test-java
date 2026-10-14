package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral draft. */
public record DeferralDraftValidator(List<DeferralDraftRule> rules) {
    public List<String> validate(DeferralDraft item) {
        List<String> problems = new ArrayList<>();
        for (DeferralDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
