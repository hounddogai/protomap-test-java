package com.acme.finance.closeops.elimination.segment;

public record MinimumEliminationTemplateAdjuster(double minimum) implements EliminationTemplateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(EliminationTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
