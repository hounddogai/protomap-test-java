package com.acme.finance.regreport.template.schedule;

public record MinimumTemplateReviewAdjuster(double minimum) implements TemplateReviewAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TemplateReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
