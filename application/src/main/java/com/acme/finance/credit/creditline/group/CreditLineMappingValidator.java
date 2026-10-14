package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a credit line mapping. */
public record CreditLineMappingValidator(List<CreditLineMappingRule> rules) {
    public List<String> validate(CreditLineMapping item) {
        List<String> problems = new ArrayList<>();
        for (CreditLineMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CreditLineMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CreditLineMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CreditLineMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
