package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStatutoryReturnTemplateAdjuster(double step) implements StatutoryReturnTemplateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StatutoryReturnTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
