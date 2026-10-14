package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationTemplateAdjuster(double step) implements EliminationTemplateFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
