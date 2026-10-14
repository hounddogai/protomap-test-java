package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingHeadcountPlanTemplateAdjuster(double step) implements HeadcountPlanTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(HeadcountPlanTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
