package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a template tier. */
public record TemplateTierValidator(List<TemplateTierRule> rules) {
    public List<String> validate(TemplateTier item) {
        List<String> problems = new ArrayList<>();
        for (TemplateTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TemplateTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TemplateTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TemplateTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
