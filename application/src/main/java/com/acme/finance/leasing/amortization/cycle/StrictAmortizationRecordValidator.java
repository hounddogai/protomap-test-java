package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict amortization record. */
public record StrictAmortizationRecordValidator(List<StrictAmortizationRecordRule> rules) {
    public List<String> validate(StrictAmortizationRecord item) {
        List<String> problems = new ArrayList<>();
        for (StrictAmortizationRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictAmortizationRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictAmortizationRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictAmortizationRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
