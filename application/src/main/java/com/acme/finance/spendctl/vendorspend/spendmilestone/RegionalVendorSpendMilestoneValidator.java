package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional vendor spend milestone. */
public record RegionalVendorSpendMilestoneValidator(List<RegionalVendorSpendMilestoneRule> rules) {
    public List<String> validate(RegionalVendorSpendMilestone item) {
        List<String> problems = new ArrayList<>();
        for (RegionalVendorSpendMilestoneRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(RegionalVendorSpendMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalVendorSpendMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalVendorSpendMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
