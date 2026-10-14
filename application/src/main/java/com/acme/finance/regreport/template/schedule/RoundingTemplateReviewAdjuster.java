package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateReviewAdjuster(double step) implements TemplateReviewAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
