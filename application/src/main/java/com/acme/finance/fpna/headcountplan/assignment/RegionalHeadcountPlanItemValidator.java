package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional headcount plan item. */
public record RegionalHeadcountPlanItemValidator(List<RegionalHeadcountPlanItemRule> rules) {
    public List<String> validate(RegionalHeadcountPlanItem item) {
        List<String> problems = new ArrayList<>();
        for (RegionalHeadcountPlanItemRule rule : rules) {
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

    public void requireValid(RegionalHeadcountPlanItem item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalHeadcountPlanItem> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalHeadcountPlanItem item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
