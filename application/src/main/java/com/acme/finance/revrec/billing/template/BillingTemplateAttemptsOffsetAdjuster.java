package com.acme.finance.revrec.billing.template;

public record BillingTemplateAttemptsOffsetAdjuster(double weight) implements BillingTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(BillingTemplate item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
