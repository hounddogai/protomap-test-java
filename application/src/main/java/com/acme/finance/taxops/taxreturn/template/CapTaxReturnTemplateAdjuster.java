package com.acme.finance.taxops.taxreturn.template;

public record CapTaxReturnTemplateAdjuster(double cap) implements TaxReturnTemplateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxReturnTemplate item, double value) {
        return Math.min(value, cap);
    }
}
