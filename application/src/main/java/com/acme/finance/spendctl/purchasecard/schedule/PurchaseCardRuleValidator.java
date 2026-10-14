package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a purchase card rule. */
public record PurchaseCardRuleValidator(List<PurchaseCardRuleRule> rules) {
    public List<String> validate(PurchaseCardRule item) {
        List<String> problems = new ArrayList<>();
        for (PurchaseCardRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PurchaseCardRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PurchaseCardRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PurchaseCardRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
