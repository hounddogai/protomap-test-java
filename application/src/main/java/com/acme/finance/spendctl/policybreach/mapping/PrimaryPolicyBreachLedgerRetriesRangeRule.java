package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPolicyBreachLedgerRetriesRangeRule(int min, int max) implements PrimaryPolicyBreachLedgerRule {
    @Override
    public List<String> check(PrimaryPolicyBreachLedger item) {
        int value = item.getRetries();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("retries %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("retries %s is above %s", value, max));
        }
        return problems;
    }
}
