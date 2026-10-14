package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingTemplatePolicyAdjuster(double step) implements RollingTemplatePolicyFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingTemplatePolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
