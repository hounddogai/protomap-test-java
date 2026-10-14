package com.acme.finance.revrec.contract.recorditem;

public record MinimumContractQuotaAdjuster(double minimum) implements ContractQuotaModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ContractQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
