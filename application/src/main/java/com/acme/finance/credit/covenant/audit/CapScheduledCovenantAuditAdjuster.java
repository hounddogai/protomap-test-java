package com.acme.finance.credit.covenant.audit;

public record CapScheduledCovenantAuditAdjuster(double cap) implements ScheduledCovenantAuditModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledCovenantAudit item, double value) {
        return Math.min(value, cap);
    }
}
