package com.acme.finance.fpna.driver.driveroverride;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a driver schedule. */
public record DriverScheduleValidator(List<DriverScheduleRule> rules) {
    public List<String> validate(DriverSchedule item) {
        List<String> problems = new ArrayList<>();
        for (DriverScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DriverSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DriverSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DriverSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
