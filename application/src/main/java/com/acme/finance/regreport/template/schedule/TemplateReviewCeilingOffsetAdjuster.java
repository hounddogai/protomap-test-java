package com.acme.finance.regreport.template.schedule;

public record TemplateReviewCeilingOffsetAdjuster(double weight) implements TemplateReviewAdjuster {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(TemplateReview item, double value) {
        return value + item.getCeiling() * weight;
    }
}
