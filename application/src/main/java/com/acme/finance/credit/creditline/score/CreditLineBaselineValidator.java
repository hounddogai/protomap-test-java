package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a credit line baseline. */
public record CreditLineBaselineValidator(List<CreditLineBaselineRule> rules) {
    public List<String> validate(CreditLineBaseline item) {
        List<String> problems = new ArrayList<>();
        for (CreditLineBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CreditLineBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CreditLineBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CreditLineBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
