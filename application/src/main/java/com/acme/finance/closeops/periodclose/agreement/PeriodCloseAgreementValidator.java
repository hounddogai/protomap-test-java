package com.acme.finance.closeops.periodclose.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a period close agreement. */
public record PeriodCloseAgreementValidator(List<PeriodCloseAgreementRule> rules) {
    public List<String> validate(PeriodCloseAgreement item) {
        List<String> problems = new ArrayList<>();
        for (PeriodCloseAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PeriodCloseAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PeriodCloseAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PeriodCloseAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
