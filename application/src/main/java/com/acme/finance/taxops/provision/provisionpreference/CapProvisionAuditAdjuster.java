package com.acme.finance.taxops.provision.provisionpreference;

public record CapProvisionAuditAdjuster(double cap) implements ProvisionAuditAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ProvisionAudit item, double value) {
        return Math.min(value, cap);
    }
}
