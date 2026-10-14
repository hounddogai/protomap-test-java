package com.acme.finance.regreport.submission.milestone;

public record SubmissionTemplateWeightOffsetAdjuster(double weight) implements SubmissionTemplateModifier {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(SubmissionTemplate item, double value) {
        return value + item.getWeight() * weight;
    }
}
