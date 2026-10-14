package com.acme.finance.taxops.taxreturn.profile;

import java.util.Map;

public record LabelGlobalTaxReturnLedgerAdjuster(Map<String, Double> factors) implements GlobalTaxReturnLedgerStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(GlobalTaxReturnLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
