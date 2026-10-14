package com.acme.finance.leasing.amortization.amortizationoverride;

public record CapAmortizationTemplateAdjuster(double cap) implements AmortizationTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AmortizationTemplate item, double value) {
        return Math.min(value, cap);
    }
}
