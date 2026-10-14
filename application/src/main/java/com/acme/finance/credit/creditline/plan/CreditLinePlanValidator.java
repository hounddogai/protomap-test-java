package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a credit line plan. */
public record CreditLinePlanValidator(List<CreditLinePlanRule> rules) {
    public List<String> validate(CreditLinePlan item) {
        List<String> problems = new ArrayList<>();
        for (CreditLinePlanRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CreditLinePlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CreditLinePlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CreditLinePlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
