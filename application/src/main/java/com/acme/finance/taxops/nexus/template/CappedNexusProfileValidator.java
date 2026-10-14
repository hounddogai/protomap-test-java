package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped nexus profile. */
public record CappedNexusProfileValidator(List<CappedNexusProfileRule> rules) {
    public List<String> validate(CappedNexusProfile item) {
        List<String> problems = new ArrayList<>();
        for (CappedNexusProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedNexusProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedNexusProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedNexusProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
