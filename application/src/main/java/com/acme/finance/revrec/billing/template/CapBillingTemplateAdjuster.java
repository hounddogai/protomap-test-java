package com.acme.finance.revrec.billing.template;

public record CapBillingTemplateAdjuster(double cap) implements BillingTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingTemplate item, double value) {
        return Math.min(value, cap);
    }
}
