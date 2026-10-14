package com.acme.finance.regreport.statutoryreturn.template;

public record CapStatutoryReturnTemplateAdjuster(double cap) implements StatutoryReturnTemplateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnTemplate item, double value) {
        return Math.min(value, cap);
    }
}
