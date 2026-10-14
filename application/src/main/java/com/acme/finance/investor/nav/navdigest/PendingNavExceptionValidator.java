package com.acme.finance.investor.nav.navdigest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending nav exception. */
public record PendingNavExceptionValidator(List<PendingNavExceptionRule> rules) {
    public List<String> validate(PendingNavException item) {
        List<String> problems = new ArrayList<>();
        for (PendingNavExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingNavException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingNavException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingNavException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
