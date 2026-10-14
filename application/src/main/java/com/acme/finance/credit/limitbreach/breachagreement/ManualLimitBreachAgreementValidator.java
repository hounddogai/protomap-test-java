package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual limit breach agreement. */
public record ManualLimitBreachAgreementValidator(List<ManualLimitBreachAgreementRule> rules) {
    public List<String> validate(ManualLimitBreachAgreement item) {
        List<String> problems = new ArrayList<>();
        for (ManualLimitBreachAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualLimitBreachAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualLimitBreachAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualLimitBreachAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
