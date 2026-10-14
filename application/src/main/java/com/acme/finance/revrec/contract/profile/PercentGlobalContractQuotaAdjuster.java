package com.acme.finance.revrec.contract.profile;

public record PercentGlobalContractQuotaAdjuster(double percent) implements GlobalContractQuotaStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalContractQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
