package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback vendor spend segment. */
public record FallbackVendorSpendSegmentValidator(List<FallbackVendorSpendSegmentRule> rules) {
    public List<String> validate(FallbackVendorSpendSegment item) {
        List<String> problems = new ArrayList<>();
        for (FallbackVendorSpendSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackVendorSpendSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackVendorSpendSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackVendorSpendSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
