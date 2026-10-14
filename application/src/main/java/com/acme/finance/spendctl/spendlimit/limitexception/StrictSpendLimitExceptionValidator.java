package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict spend limit exception. */
public record StrictSpendLimitExceptionValidator(List<StrictSpendLimitExceptionRule> rules) {
    public List<String> validate(StrictSpendLimitException item) {
        List<String> problems = new ArrayList<>();
        for (StrictSpendLimitExceptionRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(StrictSpendLimitException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictSpendLimitException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictSpendLimitException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
