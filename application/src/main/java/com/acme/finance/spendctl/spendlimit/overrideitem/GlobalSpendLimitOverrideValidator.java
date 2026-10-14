package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global spend limit override. */
public record GlobalSpendLimitOverrideValidator(List<GlobalSpendLimitOverrideRule> rules) {
    public List<String> validate(GlobalSpendLimitOverride item) {
        List<String> problems = new ArrayList<>();
        for (GlobalSpendLimitOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalSpendLimitOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalSpendLimitOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalSpendLimitOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
