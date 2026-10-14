package com.acme.finance.closeops.elimination.eliminationpolicy;

public record CapEliminationAuditAdjuster(double cap) implements EliminationAuditFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(EliminationAudit item, double value) {
        return Math.min(value, cap);
    }
}
