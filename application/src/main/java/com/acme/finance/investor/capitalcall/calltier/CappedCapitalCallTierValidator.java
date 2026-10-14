package com.acme.finance.investor.capitalcall.calltier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped capital call tier. */
public record CappedCapitalCallTierValidator(List<CappedCapitalCallTierRule> rules) {
    public List<String> validate(CappedCapitalCallTier item) {
        List<String> problems = new ArrayList<>();
        for (CappedCapitalCallTierRule rule : rules) {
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

    public void requireValid(CappedCapitalCallTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedCapitalCallTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedCapitalCallTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
