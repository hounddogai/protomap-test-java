package com.acme.finance.revrec.deferral.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral agreement. */
public record DeferralAgreementValidator(List<DeferralAgreementRule> rules) {
    public List<String> validate(DeferralAgreement item) {
        List<String> problems = new ArrayList<>();
        for (DeferralAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
