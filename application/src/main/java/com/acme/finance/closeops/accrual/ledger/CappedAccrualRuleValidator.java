package com.acme.finance.closeops.accrual.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped accrual rule. */
public record CappedAccrualRuleValidator(List<CappedAccrualRuleRule> rules) {
    public List<String> validate(CappedAccrualRule item) {
        List<String> problems = new ArrayList<>();
        for (CappedAccrualRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedAccrualRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedAccrualRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedAccrualRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
