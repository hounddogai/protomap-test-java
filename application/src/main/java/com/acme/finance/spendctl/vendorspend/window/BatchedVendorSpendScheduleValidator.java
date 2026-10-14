package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched vendor spend schedule. */
public record BatchedVendorSpendScheduleValidator(List<BatchedVendorSpendScheduleRule> rules) {
    public List<String> validate(BatchedVendorSpendSchedule item) {
        List<String> problems = new ArrayList<>();
        for (BatchedVendorSpendScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedVendorSpendSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedVendorSpendSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedVendorSpendSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
