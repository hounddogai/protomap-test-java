package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

public record PercentRollingStatutoryReturnAuditAdjuster(
        double percent) implements RollingStatutoryReturnAuditAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingStatutoryReturnAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
