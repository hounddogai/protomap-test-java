package com.acme.finance.credit.covenant.audit;

public record PercentScheduledCovenantAuditAdjuster(double percent) implements ScheduledCovenantAuditModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledCovenantAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
