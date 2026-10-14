package com.acme.finance.taxops.provision.provisionpreference;

public record PercentProvisionAuditAdjuster(double percent) implements ProvisionAuditAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ProvisionAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
