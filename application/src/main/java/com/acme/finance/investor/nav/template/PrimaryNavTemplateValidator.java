package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary nav template. */
public record PrimaryNavTemplateValidator(List<PrimaryNavTemplateRule> rules) {
    public List<String> validate(PrimaryNavTemplate item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryNavTemplateRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(PrimaryNavTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryNavTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryNavTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
