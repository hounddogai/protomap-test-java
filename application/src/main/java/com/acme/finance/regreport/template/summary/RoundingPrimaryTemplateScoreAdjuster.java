package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryTemplateScoreAdjuster(double step) implements PrimaryTemplateScoreFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryTemplateScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
