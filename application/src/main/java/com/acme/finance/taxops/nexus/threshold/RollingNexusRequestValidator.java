package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling nexus request. */
public record RollingNexusRequestValidator(List<RollingNexusRequestRule> rules) {
    public List<String> validate(RollingNexusRequest item) {
        List<String> problems = new ArrayList<>();
        for (RollingNexusRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingNexusRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingNexusRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingNexusRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
