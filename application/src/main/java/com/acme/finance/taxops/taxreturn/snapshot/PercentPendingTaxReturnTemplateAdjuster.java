package com.acme.finance.taxops.taxreturn.snapshot;

public record PercentPendingTaxReturnTemplateAdjuster(double percent) implements PendingTaxReturnTemplateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingTaxReturnTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
