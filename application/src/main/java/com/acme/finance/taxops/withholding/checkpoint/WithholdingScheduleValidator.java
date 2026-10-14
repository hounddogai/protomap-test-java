package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a withholding schedule. */
public record WithholdingScheduleValidator(List<WithholdingScheduleRule> rules) {
    public List<String> validate(WithholdingSchedule item) {
        List<String> problems = new ArrayList<>();
        for (WithholdingScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WithholdingSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WithholdingSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WithholdingSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
