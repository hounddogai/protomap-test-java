package com.acme.finance.revrec.contract.agreement;

public record ContractExceptionLimitOffsetAdjuster(double weight) implements ContractExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(ContractException item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
