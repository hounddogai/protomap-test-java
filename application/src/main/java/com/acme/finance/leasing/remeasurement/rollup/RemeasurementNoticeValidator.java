package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a remeasurement notice. */
public record RemeasurementNoticeValidator(List<RemeasurementNoticeRule> rules) {
    public List<String> validate(RemeasurementNotice item) {
        List<String> problems = new ArrayList<>();
        for (RemeasurementNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RemeasurementNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RemeasurementNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RemeasurementNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
