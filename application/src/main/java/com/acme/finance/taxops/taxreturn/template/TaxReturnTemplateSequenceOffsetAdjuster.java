package com.acme.finance.taxops.taxreturn.template;

public record TaxReturnTemplateSequenceOffsetAdjuster(double weight) implements TaxReturnTemplateModifier {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(TaxReturnTemplate item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
