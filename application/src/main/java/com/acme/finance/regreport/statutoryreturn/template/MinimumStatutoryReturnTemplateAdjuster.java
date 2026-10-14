package com.acme.finance.regreport.statutoryreturn.template;

public record MinimumStatutoryReturnTemplateAdjuster(double minimum) implements StatutoryReturnTemplateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StatutoryReturnTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
