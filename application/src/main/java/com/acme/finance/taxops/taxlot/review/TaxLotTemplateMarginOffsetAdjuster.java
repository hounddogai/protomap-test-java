package com.acme.finance.taxops.taxlot.review;

public record TaxLotTemplateMarginOffsetAdjuster(double weight) implements TaxLotTemplateFactor {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(TaxLotTemplate item, double value) {
        return value + item.getMargin() * weight;
    }
}
