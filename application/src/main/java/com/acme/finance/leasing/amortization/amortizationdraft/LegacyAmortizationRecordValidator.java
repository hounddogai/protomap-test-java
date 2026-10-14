package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy amortization record. */
public record LegacyAmortizationRecordValidator(List<LegacyAmortizationRecordRule> rules) {
    public List<String> validate(LegacyAmortizationRecord item) {
        List<String> problems = new ArrayList<>();
        for (LegacyAmortizationRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyAmortizationRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyAmortizationRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyAmortizationRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
