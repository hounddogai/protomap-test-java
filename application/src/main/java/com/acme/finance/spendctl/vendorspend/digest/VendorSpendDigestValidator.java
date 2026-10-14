package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a vendor spend digest. */
public record VendorSpendDigestValidator(List<VendorSpendDigestRule> rules) {
    public List<String> validate(VendorSpendDigest item) {
        List<String> problems = new ArrayList<>();
        for (VendorSpendDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VendorSpendDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VendorSpendDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VendorSpendDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
