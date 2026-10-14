package com.acme.finance.taxops.provision.summary;

public record PercentGlobalProvisionBaselineAdjuster(double percent) implements GlobalProvisionBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalProvisionBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
