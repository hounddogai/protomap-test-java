package com.acme.finance.revrec.contract.window;

public record LenientContractVarianceVersionOffsetAdjuster(double weight) implements LenientContractVarianceFactor {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(LenientContractVariance item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
