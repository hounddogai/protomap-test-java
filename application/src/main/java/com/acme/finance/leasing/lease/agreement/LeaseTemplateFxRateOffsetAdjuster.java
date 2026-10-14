package com.acme.finance.leasing.lease.agreement;

public record LeaseTemplateFxRateOffsetAdjuster(double weight) implements LeaseTemplateFactor {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(LeaseTemplate item, double value) {
        return value + item.getFxRate() * weight;
    }
}
