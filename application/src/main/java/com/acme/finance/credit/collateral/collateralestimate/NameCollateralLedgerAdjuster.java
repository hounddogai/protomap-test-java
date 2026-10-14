package com.acme.finance.credit.collateral.collateralestimate;

import java.util.Map;

public record NameCollateralLedgerAdjuster(Map<String, Double> factors) implements CollateralLedgerStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CollateralLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
