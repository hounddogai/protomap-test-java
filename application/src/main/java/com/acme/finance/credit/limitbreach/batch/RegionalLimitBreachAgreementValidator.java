package com.acme.finance.credit.limitbreach.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional limit breach agreement. */
public record RegionalLimitBreachAgreementValidator(List<RegionalLimitBreachAgreementRule> rules) {
    public List<String> validate(RegionalLimitBreachAgreement item) {
        List<String> problems = new ArrayList<>();
        for (RegionalLimitBreachAgreementRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(RegionalLimitBreachAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalLimitBreachAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalLimitBreachAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
