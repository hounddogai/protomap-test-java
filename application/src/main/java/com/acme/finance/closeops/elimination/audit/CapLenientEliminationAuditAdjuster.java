package com.acme.finance.closeops.elimination.audit;

public record CapLenientEliminationAuditAdjuster(double cap) implements LenientEliminationAuditModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientEliminationAudit item, double value) {
        return Math.min(value, cap);
    }
}
