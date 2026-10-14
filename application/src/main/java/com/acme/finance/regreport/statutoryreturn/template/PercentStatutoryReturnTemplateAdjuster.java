package com.acme.finance.regreport.statutoryreturn.template;

public record PercentStatutoryReturnTemplateAdjuster(double percent) implements StatutoryReturnTemplateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
