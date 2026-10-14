package com.acme.finance.revrec.contract.quota;

public record MinimumTieredContractQuotaAdjuster(double minimum) implements TieredContractQuotaModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredContractQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
