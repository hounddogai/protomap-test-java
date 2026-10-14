package com.acme.finance.investor.nav.navoverride;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal nav mapping. */
public record SeasonalNavMappingValidator(List<SeasonalNavMappingRule> rules) {
    public List<String> validate(SeasonalNavMapping item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalNavMappingRule rule : rules) {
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

    public void requireValid(SeasonalNavMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalNavMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalNavMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
