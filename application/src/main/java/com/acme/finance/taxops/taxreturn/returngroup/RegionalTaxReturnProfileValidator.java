package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional tax return profile. */
public record RegionalTaxReturnProfileValidator(List<RegionalTaxReturnProfileRule> rules) {
    public List<String> validate(RegionalTaxReturnProfile item) {
        List<String> problems = new ArrayList<>();
        for (RegionalTaxReturnProfileRule rule : rules) {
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

    public void requireValid(RegionalTaxReturnProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalTaxReturnProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalTaxReturnProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
