package com.acme.finance.revrec.contract.window;

public record PercentLenientContractVarianceAdjuster(double percent) implements LenientContractVarianceFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientContractVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
