package com.acme.finance.revrec.billing.template;

public record PercentBillingTemplateAdjuster(double percent) implements BillingTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BillingTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
