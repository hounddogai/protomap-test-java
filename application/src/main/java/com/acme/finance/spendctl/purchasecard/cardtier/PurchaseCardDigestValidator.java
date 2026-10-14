package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a purchase card digest. */
public record PurchaseCardDigestValidator(List<PurchaseCardDigestRule> rules) {
    public List<String> validate(PurchaseCardDigest item) {
        List<String> problems = new ArrayList<>();
        for (PurchaseCardDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PurchaseCardDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PurchaseCardDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PurchaseCardDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
