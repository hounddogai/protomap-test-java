package com.acme.finance.regreport.statutoryreturn.group;

public record CapStatutoryReturnAuditAdjuster(double cap) implements StatutoryReturnAuditFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnAudit item, double value) {
        return Math.min(value, cap);
    }
}
