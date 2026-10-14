package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a limit breach quota. */
public record LimitBreachQuotaValidator(List<LimitBreachQuotaRule> rules) {
    public List<String> validate(LimitBreachQuota item) {
        List<String> problems = new ArrayList<>();
        for (LimitBreachQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LimitBreachQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LimitBreachQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LimitBreachQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
