package com.acme.finance.credit.covenant.covenanttarget;

public record PercentPrimaryCovenantAuditAdjuster(double percent) implements PrimaryCovenantAuditModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryCovenantAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
