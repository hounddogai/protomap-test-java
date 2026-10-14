package com.acme.finance.closeops.periodclose.variance;

public record MinimumTieredPeriodCloseAuditAdjuster(double minimum) implements TieredPeriodCloseAuditFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredPeriodCloseAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
