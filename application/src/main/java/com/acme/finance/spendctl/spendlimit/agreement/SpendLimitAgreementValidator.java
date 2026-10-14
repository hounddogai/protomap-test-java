package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a spend limit agreement. */
public record SpendLimitAgreementValidator(List<SpendLimitAgreementRule> rules) {
    public List<String> validate(SpendLimitAgreement item) {
        List<String> problems = new ArrayList<>();
        for (SpendLimitAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SpendLimitAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SpendLimitAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SpendLimitAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
