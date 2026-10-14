package com.acme.finance.regreport.template.audit;

public record TemplateScoreDiscountOffsetAdjuster(double weight) implements TemplateScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(TemplateScore item, double value) {
        return value + item.getDiscount() * weight;
    }
}
