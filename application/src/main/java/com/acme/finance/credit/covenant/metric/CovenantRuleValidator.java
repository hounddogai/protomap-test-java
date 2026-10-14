package com.acme.finance.credit.covenant.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a covenant rule. */
public record CovenantRuleValidator(List<CovenantRuleRule> rules) {
    public List<String> validate(CovenantRule item) {
        List<String> problems = new ArrayList<>();
        for (CovenantRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CovenantRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CovenantRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CovenantRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
