package com.acme.finance.leasing.rightofuse.useplan;

public record MinimumLegacyRightOfUseAuditAdjuster(double minimum) implements LegacyRightOfUseAuditFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyRightOfUseAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
