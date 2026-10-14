package com.acme.finance.revrec.contract.quota;

public record PercentTieredContractQuotaAdjuster(double percent) implements TieredContractQuotaModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredContractQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
