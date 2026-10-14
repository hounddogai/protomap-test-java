package com.acme.finance.closeops.periodclose.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal period close template. */
public record SeasonalPeriodCloseTemplateValidator(List<SeasonalPeriodCloseTemplateRule> rules) {
    public List<String> validate(SeasonalPeriodCloseTemplate item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalPeriodCloseTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalPeriodCloseTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalPeriodCloseTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalPeriodCloseTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
