package com.acme.finance.spendctl.vendorspend.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional vendor spend ledger. */
public record RegionalVendorSpendLedgerValidator(List<RegionalVendorSpendLedgerRule> rules) {
    public List<String> validate(RegionalVendorSpendLedger item) {
        List<String> problems = new ArrayList<>();
        for (RegionalVendorSpendLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalVendorSpendLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalVendorSpendLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalVendorSpendLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
