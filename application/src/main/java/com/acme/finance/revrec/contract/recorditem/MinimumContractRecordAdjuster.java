package com.acme.finance.revrec.contract.recorditem;

public record MinimumContractRecordAdjuster(double minimum) implements ContractRecordFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ContractRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
