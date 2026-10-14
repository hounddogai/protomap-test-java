package com.acme.finance.regreport.template.notice;

public record TemplateAdjustmentTaxRateOffsetAdjuster(double weight) implements TemplateAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(TemplateAdjustment item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
