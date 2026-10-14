package com.acme.finance.credit.collateral.collateralestimate;

public record MinimumCollateralAuditAdjuster(double minimum) implements CollateralAuditModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CollateralAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
