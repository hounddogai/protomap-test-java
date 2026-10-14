package com.acme.finance.taxops.withholding.ledger;

import java.util.Map;

public record NameWithholdingLedgerAdjuster(Map<String, Double> factors) implements WithholdingLedgerStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(WithholdingLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
