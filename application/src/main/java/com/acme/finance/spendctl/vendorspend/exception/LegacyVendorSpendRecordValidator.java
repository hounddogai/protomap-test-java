package com.acme.finance.spendctl.vendorspend.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy vendor spend record. */
public record LegacyVendorSpendRecordValidator(List<LegacyVendorSpendRecordRule> rules) {
    public List<String> validate(LegacyVendorSpendRecord item) {
        List<String> problems = new ArrayList<>();
        for (LegacyVendorSpendRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyVendorSpendRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyVendorSpendRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyVendorSpendRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
