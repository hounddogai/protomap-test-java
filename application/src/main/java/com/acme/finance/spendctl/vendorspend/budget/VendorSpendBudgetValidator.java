package com.acme.finance.spendctl.vendorspend.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a vendor spend budget. */
public record VendorSpendBudgetValidator(List<VendorSpendBudgetRule> rules) {
    public List<String> validate(VendorSpendBudget item) {
        List<String> problems = new ArrayList<>();
        for (VendorSpendBudgetRule rule : rules) {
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

    public void requireValid(VendorSpendBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VendorSpendBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VendorSpendBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
