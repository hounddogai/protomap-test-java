package com.acme.finance.taxops.taxreturn.assignment;

public record TaxReturnAgreementMarginOffsetAdjuster(double weight) implements TaxReturnAgreementModifier {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(TaxReturnAgreement item, double value) {
        return value + item.getMargin() * weight;
    }
}
