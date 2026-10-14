package com.acme.finance.taxops.taxreturn.snapshot;

public record CapPendingTaxReturnTemplateAdjuster(double cap) implements PendingTaxReturnTemplateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingTaxReturnTemplate item, double value) {
        return Math.min(value, cap);
    }
}
