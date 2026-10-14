package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal cash position template. */
public record SeasonalCashPositionTemplateValidator(List<SeasonalCashPositionTemplateRule> rules) {
    public List<String> validate(SeasonalCashPositionTemplate item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalCashPositionTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalCashPositionTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalCashPositionTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalCashPositionTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
