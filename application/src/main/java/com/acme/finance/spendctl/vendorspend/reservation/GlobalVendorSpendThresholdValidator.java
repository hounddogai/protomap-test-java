package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global vendor spend threshold. */
public record GlobalVendorSpendThresholdValidator(List<GlobalVendorSpendThresholdRule> rules) {
    public List<String> validate(GlobalVendorSpendThreshold item) {
        List<String> problems = new ArrayList<>();
        for (GlobalVendorSpendThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalVendorSpendThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalVendorSpendThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalVendorSpendThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
