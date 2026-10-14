package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a vendor spend plan. */
public record VendorSpendPlanValidator(List<VendorSpendPlanRule> rules) {
    public List<String> validate(VendorSpendPlan item) {
        List<String> problems = new ArrayList<>();
        for (VendorSpendPlanRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VendorSpendPlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VendorSpendPlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VendorSpendPlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
