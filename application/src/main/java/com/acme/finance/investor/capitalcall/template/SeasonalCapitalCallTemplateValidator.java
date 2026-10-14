package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal capital call template. */
public record SeasonalCapitalCallTemplateValidator(List<SeasonalCapitalCallTemplateRule> rules) {
    public List<String> validate(SeasonalCapitalCallTemplate item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalCapitalCallTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalCapitalCallTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalCapitalCallTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalCapitalCallTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
