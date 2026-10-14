package com.acme.finance.credit.collateral.collateralestimate;

public record CapCollateralAuditAdjuster(double cap) implements CollateralAuditModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CollateralAudit item, double value) {
        return Math.min(value, cap);
    }
}
