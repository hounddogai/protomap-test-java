package com.acme.finance.closeops.elimination.audit;

public record PercentLenientEliminationAuditAdjuster(double percent) implements LenientEliminationAuditModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientEliminationAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
