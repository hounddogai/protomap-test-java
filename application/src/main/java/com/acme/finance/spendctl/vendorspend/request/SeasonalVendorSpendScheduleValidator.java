package com.acme.finance.spendctl.vendorspend.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal vendor spend schedule. */
public record SeasonalVendorSpendScheduleValidator(List<SeasonalVendorSpendScheduleRule> rules) {
    public List<String> validate(SeasonalVendorSpendSchedule item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalVendorSpendScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalVendorSpendSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalVendorSpendSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalVendorSpendSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
