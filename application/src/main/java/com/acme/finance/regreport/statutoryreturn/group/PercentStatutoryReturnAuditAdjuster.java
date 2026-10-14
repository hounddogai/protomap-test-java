package com.acme.finance.regreport.statutoryreturn.group;

public record PercentStatutoryReturnAuditAdjuster(double percent) implements StatutoryReturnAuditFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
