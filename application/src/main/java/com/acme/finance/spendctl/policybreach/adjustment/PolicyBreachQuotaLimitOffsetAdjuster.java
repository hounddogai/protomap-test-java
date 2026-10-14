package com.acme.finance.spendctl.policybreach.adjustment;

public record PolicyBreachQuotaLimitOffsetAdjuster(double weight) implements PolicyBreachQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachQuota item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
