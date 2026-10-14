package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict nav policy. */
public record StrictNavPolicyValidator(List<StrictNavPolicyRule> rules) {
    public List<String> validate(StrictNavPolicy item) {
        List<String> problems = new ArrayList<>();
        for (StrictNavPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictNavPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictNavPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictNavPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
