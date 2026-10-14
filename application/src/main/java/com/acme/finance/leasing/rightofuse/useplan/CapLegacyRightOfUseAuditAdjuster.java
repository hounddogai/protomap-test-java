package com.acme.finance.leasing.rightofuse.useplan;

public record CapLegacyRightOfUseAuditAdjuster(double cap) implements LegacyRightOfUseAuditFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyRightOfUseAudit item, double value) {
        return Math.min(value, cap);
    }
}
