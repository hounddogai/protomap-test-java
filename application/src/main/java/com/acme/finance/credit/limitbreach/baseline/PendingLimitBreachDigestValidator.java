package com.acme.finance.credit.limitbreach.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending limit breach digest. */
public record PendingLimitBreachDigestValidator(List<PendingLimitBreachDigestRule> rules) {
    public List<String> validate(PendingLimitBreachDigest item) {
        List<String> problems = new ArrayList<>();
        for (PendingLimitBreachDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingLimitBreachDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingLimitBreachDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingLimitBreachDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
