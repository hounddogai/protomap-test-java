package com.acme.finance.regreport.template.schedule;

public record PercentTemplateReviewAdjuster(double percent) implements TemplateReviewAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
