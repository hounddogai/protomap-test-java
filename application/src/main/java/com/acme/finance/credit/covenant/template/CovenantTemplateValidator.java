package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a covenant template. */
public record CovenantTemplateValidator(List<CovenantTemplateRule> rules) {
    public List<String> validate(CovenantTemplate item) {
        List<String> problems = new ArrayList<>();
        for (CovenantTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CovenantTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CovenantTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CovenantTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
