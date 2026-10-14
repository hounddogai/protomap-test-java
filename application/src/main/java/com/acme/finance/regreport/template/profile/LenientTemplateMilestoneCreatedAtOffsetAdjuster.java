package com.acme.finance.regreport.template.profile;

public record LenientTemplateMilestoneCreatedAtOffsetAdjuster(double weight) implements LenientTemplateMilestoneStep {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(LenientTemplateMilestone item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
