package com.acme.finance.spendctl.vendorspend.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a vendor spend request. */
public record VendorSpendRequestValidator(List<VendorSpendRequestRule> rules) {
    public List<String> validate(VendorSpendRequest item) {
        List<String> problems = new ArrayList<>();
        for (VendorSpendRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VendorSpendRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VendorSpendRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VendorSpendRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
