package com.acme.finance.revrec.contract.profile;

public record CapGlobalContractQuotaAdjuster(double cap) implements GlobalContractQuotaStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalContractQuota item, double value) {
        return Math.min(value, cap);
    }
}
