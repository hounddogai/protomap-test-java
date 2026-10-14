package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary vendor spend budget. */
public record PrimaryVendorSpendBudgetValidator(List<PrimaryVendorSpendBudgetRule> rules) {
    public List<String> validate(PrimaryVendorSpendBudget item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryVendorSpendBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryVendorSpendBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryVendorSpendBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryVendorSpendBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
