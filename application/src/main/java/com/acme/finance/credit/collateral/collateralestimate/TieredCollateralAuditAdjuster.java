package com.acme.finance.credit.collateral.collateralestimate;

import java.util.List;

public record TieredCollateralAuditAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CollateralAuditModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CollateralAudit item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
