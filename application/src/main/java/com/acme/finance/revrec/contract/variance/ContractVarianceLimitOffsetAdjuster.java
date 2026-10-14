package com.acme.finance.revrec.contract.variance;

public record ContractVarianceLimitOffsetAdjuster(double weight) implements ContractVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(ContractVariance item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
