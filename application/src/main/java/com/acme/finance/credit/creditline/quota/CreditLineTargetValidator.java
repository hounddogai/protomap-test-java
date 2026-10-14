package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a credit line target. */
public record CreditLineTargetValidator(List<CreditLineTargetRule> rules) {
    public List<String> validate(CreditLineTarget item) {
        List<String> problems = new ArrayList<>();
        for (CreditLineTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CreditLineTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CreditLineTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CreditLineTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
