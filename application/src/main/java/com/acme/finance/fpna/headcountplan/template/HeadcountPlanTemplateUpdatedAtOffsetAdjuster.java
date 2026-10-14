package com.acme.finance.fpna.headcountplan.template;

public record HeadcountPlanTemplateUpdatedAtOffsetAdjuster(double weight) implements HeadcountPlanTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(HeadcountPlanTemplate item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
