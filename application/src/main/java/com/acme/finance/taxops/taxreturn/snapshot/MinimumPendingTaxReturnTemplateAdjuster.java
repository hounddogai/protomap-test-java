package com.acme.finance.taxops.taxreturn.snapshot;

public record MinimumPendingTaxReturnTemplateAdjuster(double minimum) implements PendingTaxReturnTemplateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingTaxReturnTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
