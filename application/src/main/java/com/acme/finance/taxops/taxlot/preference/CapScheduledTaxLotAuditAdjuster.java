package com.acme.finance.taxops.taxlot.preference;

public record CapScheduledTaxLotAuditAdjuster(double cap) implements ScheduledTaxLotAuditModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledTaxLotAudit item, double value) {
        return Math.min(value, cap);
    }
}
