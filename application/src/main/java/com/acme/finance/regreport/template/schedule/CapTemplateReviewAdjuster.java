package com.acme.finance.regreport.template.schedule;

public record CapTemplateReviewAdjuster(double cap) implements TemplateReviewAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateReview item, double value) {
        return Math.min(value, cap);
    }
}
