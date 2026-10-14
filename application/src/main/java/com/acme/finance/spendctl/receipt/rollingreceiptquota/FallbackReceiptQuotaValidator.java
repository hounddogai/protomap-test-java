package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback receipt quota. */
public record FallbackReceiptQuotaValidator(List<FallbackReceiptQuotaRule> rules) {
    public List<String> validate(FallbackReceiptQuota item) {
        List<String> problems = new ArrayList<>();
        for (FallbackReceiptQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackReceiptQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackReceiptQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackReceiptQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
