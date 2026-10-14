package com.acme.finance.revrec.billing.template;

public record BillingAgreementFxRateOffsetAdjuster(double weight) implements BillingAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(BillingAgreement item, double value) {
        return value + item.getFxRate() * weight;
    }
}
