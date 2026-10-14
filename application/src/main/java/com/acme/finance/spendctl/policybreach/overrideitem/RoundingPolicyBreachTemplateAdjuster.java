package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachTemplateAdjuster(double step) implements PolicyBreachTemplateFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
