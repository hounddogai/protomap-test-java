package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal tax return template. */
public record SeasonalTaxReturnTemplateValidator(List<SeasonalTaxReturnTemplateRule> rules) {
    public List<String> validate(SeasonalTaxReturnTemplate item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalTaxReturnTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalTaxReturnTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalTaxReturnTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalTaxReturnTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
