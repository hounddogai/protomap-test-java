package com.acme.finance.regreport.template.assignment;

public record TemplateMilestoneLimitOffsetAdjuster(double weight) implements TemplateMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(TemplateMilestone item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
