package com.acme.finance.revrec.contract.window;

public record MinimumLenientContractVarianceAdjuster(double minimum) implements LenientContractVarianceFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientContractVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
