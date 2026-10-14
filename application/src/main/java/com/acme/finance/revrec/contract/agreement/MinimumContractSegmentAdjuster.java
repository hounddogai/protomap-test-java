package com.acme.finance.revrec.contract.agreement;

public record MinimumContractSegmentAdjuster(double minimum) implements ContractSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ContractSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
