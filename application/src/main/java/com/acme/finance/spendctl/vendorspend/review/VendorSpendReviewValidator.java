package com.acme.finance.spendctl.vendorspend.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a vendor spend review. */
public record VendorSpendReviewValidator(List<VendorSpendReviewRule> rules) {
    public List<String> validate(VendorSpendReview item) {
        List<String> problems = new ArrayList<>();
        for (VendorSpendReviewRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VendorSpendReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VendorSpendReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VendorSpendReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
