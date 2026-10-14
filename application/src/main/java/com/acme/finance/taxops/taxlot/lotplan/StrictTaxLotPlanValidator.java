package com.acme.finance.taxops.taxlot.lotplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict tax lot plan. */
public record StrictTaxLotPlanValidator(List<StrictTaxLotPlanRule> rules) {
    public List<String> validate(StrictTaxLotPlan item) {
        List<String> problems = new ArrayList<>();
        for (StrictTaxLotPlanRule rule : rules) {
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

    public void requireValid(StrictTaxLotPlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictTaxLotPlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictTaxLotPlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
