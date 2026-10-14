package com.acme.finance.taxops.taxreturn.policy;

public record CapSeasonalTaxReturnTemplateAdjuster(double cap) implements SeasonalTaxReturnTemplateStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalTaxReturnTemplate item, double value) {
        return Math.min(value, cap);
    }
}
