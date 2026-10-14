package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped nav profile. */
public record CappedNavProfileValidator(List<CappedNavProfileRule> rules) {
    public List<String> validate(CappedNavProfile item) {
        List<String> problems = new ArrayList<>();
        for (CappedNavProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedNavProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedNavProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedNavProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
