package com.acme.finance.leasing.rightofuse.digest;

public record MinimumManualRightOfUseAuditAdjuster(double minimum) implements ManualRightOfUseAuditFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualRightOfUseAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
