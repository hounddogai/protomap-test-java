package com.acme.finance.regreport.template.rule;

public record CapStrictTemplateScoreAdjuster(double cap) implements StrictTemplateScoreModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictTemplateScore item, double value) {
        return Math.min(value, cap);
    }
}
