package com.acme.finance.taxops.nexus.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a nexus template. */
public record NexusTemplateValidator(List<NexusTemplateRule> rules) {
    public List<String> validate(NexusTemplate item) {
        List<String> problems = new ArrayList<>();
        for (NexusTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(NexusTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<NexusTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (NexusTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
