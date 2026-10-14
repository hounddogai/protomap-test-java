package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default payment schedule budget. */
public record DefaultPaymentScheduleBudgetValidator(List<DefaultPaymentScheduleBudgetRule> rules) {
    public List<String> validate(DefaultPaymentScheduleBudget item) {
        List<String> problems = new ArrayList<>();
        for (DefaultPaymentScheduleBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultPaymentScheduleBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultPaymentScheduleBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultPaymentScheduleBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
