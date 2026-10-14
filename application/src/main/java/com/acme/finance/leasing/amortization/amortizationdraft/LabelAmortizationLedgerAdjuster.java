package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.Map;

public record LabelAmortizationLedgerAdjuster(Map<String, Double> factors) implements AmortizationLedgerAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AmortizationLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
