package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingAmortizationTemplateAdjuster(double step) implements PendingAmortizationTemplateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingAmortizationTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
