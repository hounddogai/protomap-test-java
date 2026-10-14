package com.acme.finance.investor.fund.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fund schedule. */
public record FundScheduleValidator(List<FundScheduleRule> rules) {
    public List<String> validate(FundSchedule item) {
        List<String> problems = new ArrayList<>();
        for (FundScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FundSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FundSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FundSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
