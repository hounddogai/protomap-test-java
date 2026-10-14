package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled tax return record. */
public record ScheduledTaxReturnRecordValidator(List<ScheduledTaxReturnRecordRule> rules) {
    public List<String> validate(ScheduledTaxReturnRecord item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledTaxReturnRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledTaxReturnRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledTaxReturnRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledTaxReturnRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
