package com.acme.finance.leasing.amortization.amortizationoverride;

public record MinimumAmortizationTemplateAdjuster(double minimum) implements AmortizationTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AmortizationTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
