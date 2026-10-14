package com.acme.finance.regreport.template.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional template tier. */
public record RegionalTemplateTierValidator(List<RegionalTemplateTierRule> rules) {
    public List<String> validate(RegionalTemplateTier item) {
        List<String> problems = new ArrayList<>();
        for (RegionalTemplateTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalTemplateTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalTemplateTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalTemplateTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
