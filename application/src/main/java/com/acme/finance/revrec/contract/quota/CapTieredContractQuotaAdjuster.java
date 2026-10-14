package com.acme.finance.revrec.contract.quota;

public record CapTieredContractQuotaAdjuster(double cap) implements TieredContractQuotaModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredContractQuota item, double value) {
        return Math.min(value, cap);
    }
}
