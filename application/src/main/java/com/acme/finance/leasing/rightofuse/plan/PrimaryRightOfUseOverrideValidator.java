package com.acme.finance.leasing.rightofuse.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary right of use override. */
public record PrimaryRightOfUseOverrideValidator(List<PrimaryRightOfUseOverrideRule> rules) {
    public List<String> validate(PrimaryRightOfUseOverride item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryRightOfUseOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryRightOfUseOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryRightOfUseOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryRightOfUseOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
