package com.acme.finance.credit.covenant.rule;

public record PercentCovenantAuditAdjuster(double percent) implements CovenantAuditModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
