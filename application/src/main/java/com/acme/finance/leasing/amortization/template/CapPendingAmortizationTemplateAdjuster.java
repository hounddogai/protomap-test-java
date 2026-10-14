package com.acme.finance.leasing.amortization.template;

public record CapPendingAmortizationTemplateAdjuster(double cap) implements PendingAmortizationTemplateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingAmortizationTemplate item, double value) {
        return Math.min(value, cap);
    }
}
