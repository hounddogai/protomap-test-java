package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a vendor spend rule. */
public record VendorSpendRuleValidator(List<VendorSpendRuleRule> rules) {
    public List<String> validate(VendorSpendRule item) {
        List<String> problems = new ArrayList<>();
        for (VendorSpendRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VendorSpendRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VendorSpendRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VendorSpendRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
