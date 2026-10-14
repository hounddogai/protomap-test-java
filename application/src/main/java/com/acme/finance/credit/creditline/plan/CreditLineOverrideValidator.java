package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a credit line override. */
public record CreditLineOverrideValidator(List<CreditLineOverrideRule> rules) {
    public List<String> validate(CreditLineOverride item) {
        List<String> problems = new ArrayList<>();
        for (CreditLineOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CreditLineOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CreditLineOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CreditLineOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
