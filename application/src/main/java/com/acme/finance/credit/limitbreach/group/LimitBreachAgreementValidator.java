package com.acme.finance.credit.limitbreach.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a limit breach agreement. */
public record LimitBreachAgreementValidator(List<LimitBreachAgreementRule> rules) {
    public List<String> validate(LimitBreachAgreement item) {
        List<String> problems = new ArrayList<>();
        for (LimitBreachAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LimitBreachAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LimitBreachAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LimitBreachAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
