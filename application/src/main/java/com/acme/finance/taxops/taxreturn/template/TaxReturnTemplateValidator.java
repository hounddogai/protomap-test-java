package com.acme.finance.taxops.taxreturn.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax return template. */
public record TaxReturnTemplateValidator(List<TaxReturnTemplateRule> rules) {
    public List<String> validate(TaxReturnTemplate item) {
        List<String> problems = new ArrayList<>();
        for (TaxReturnTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxReturnTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxReturnTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxReturnTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
