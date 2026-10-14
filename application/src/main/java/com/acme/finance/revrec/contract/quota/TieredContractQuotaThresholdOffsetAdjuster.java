package com.acme.finance.revrec.contract.quota;

public record TieredContractQuotaThresholdOffsetAdjuster(double weight) implements TieredContractQuotaModifier {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(TieredContractQuota item, double value) {
        return value + item.getThreshold() * weight;
    }
}
