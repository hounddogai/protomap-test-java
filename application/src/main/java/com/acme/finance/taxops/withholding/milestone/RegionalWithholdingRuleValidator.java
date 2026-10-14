package com.acme.finance.taxops.withholding.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional withholding rule. */
public record RegionalWithholdingRuleValidator(List<RegionalWithholdingRuleRule> rules) {
    public List<String> validate(RegionalWithholdingRule item) {
        List<String> problems = new ArrayList<>();
        for (RegionalWithholdingRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalWithholdingRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalWithholdingRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalWithholdingRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
