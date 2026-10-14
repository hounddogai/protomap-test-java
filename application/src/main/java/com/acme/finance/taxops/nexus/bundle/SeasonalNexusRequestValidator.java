package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal nexus request. */
public record SeasonalNexusRequestValidator(List<SeasonalNexusRequestRule> rules) {
    public List<String> validate(SeasonalNexusRequest item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalNexusRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalNexusRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalNexusRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalNexusRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
