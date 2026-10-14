package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCollateralAuditAdjuster(double step) implements CollateralAuditModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CollateralAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
