package com.acme.finance.leasing.rightofuse.manifest;

public record MinimumRightOfUseAuditAdjuster(double minimum) implements RightOfUseAuditModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
