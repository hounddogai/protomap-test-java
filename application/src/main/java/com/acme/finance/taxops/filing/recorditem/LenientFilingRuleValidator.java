package com.acme.finance.taxops.filing.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient filing rule. */
public record LenientFilingRuleValidator(List<LenientFilingRuleRule> rules) {
    public List<String> validate(LenientFilingRule item) {
        List<String> problems = new ArrayList<>();
        for (LenientFilingRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientFilingRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientFilingRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientFilingRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
