package com.acme.finance.taxops.provision.window;

public record PercentProvisionPolicyAdjuster(double percent) implements ProvisionPolicyStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ProvisionPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
