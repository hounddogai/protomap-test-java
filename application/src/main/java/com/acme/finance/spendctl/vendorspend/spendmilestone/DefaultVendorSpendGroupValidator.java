package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default vendor spend group. */
public record DefaultVendorSpendGroupValidator(List<DefaultVendorSpendGroupRule> rules) {
    public List<String> validate(DefaultVendorSpendGroup item) {
        List<String> problems = new ArrayList<>();
        for (DefaultVendorSpendGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultVendorSpendGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultVendorSpendGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultVendorSpendGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
