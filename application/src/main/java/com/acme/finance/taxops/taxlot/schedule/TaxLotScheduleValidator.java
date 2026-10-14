package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax lot schedule. */
public record TaxLotScheduleValidator(List<TaxLotScheduleRule> rules) {
    public List<String> validate(TaxLotSchedule item) {
        List<String> problems = new ArrayList<>();
        for (TaxLotScheduleRule rule : rules) {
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

    public void requireValid(TaxLotSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxLotSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxLotSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
