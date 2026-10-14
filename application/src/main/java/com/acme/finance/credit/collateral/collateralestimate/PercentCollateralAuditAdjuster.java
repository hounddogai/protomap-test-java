package com.acme.finance.credit.collateral.collateralestimate;

public record PercentCollateralAuditAdjuster(double percent) implements CollateralAuditModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CollateralAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
