package com.acme.finance.spendctl.policybreach.ledger;

import java.util.Map;

public record NamePolicyBreachLedgerAdjuster(Map<String, Double> factors) implements PolicyBreachLedgerStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PolicyBreachLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
