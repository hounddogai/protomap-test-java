package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a credit line request. */
public record CreditLineRequestValidator(List<CreditLineRequestRule> rules) {
    public List<String> validate(CreditLineRequest item) {
        List<String> problems = new ArrayList<>();
        for (CreditLineRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CreditLineRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CreditLineRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CreditLineRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
