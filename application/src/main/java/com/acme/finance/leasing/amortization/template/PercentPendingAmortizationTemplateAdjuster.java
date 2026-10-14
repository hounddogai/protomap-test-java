package com.acme.finance.leasing.amortization.template;

public record PercentPendingAmortizationTemplateAdjuster(
        double percent) implements PendingAmortizationTemplateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingAmortizationTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
