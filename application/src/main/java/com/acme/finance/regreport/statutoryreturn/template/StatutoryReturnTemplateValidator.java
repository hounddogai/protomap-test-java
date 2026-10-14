package com.acme.finance.regreport.statutoryreturn.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a statutory return template. */
public record StatutoryReturnTemplateValidator(List<StatutoryReturnTemplateRule> rules) {
    public List<String> validate(StatutoryReturnTemplate item) {
        List<String> problems = new ArrayList<>();
        for (StatutoryReturnTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StatutoryReturnTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StatutoryReturnTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StatutoryReturnTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
