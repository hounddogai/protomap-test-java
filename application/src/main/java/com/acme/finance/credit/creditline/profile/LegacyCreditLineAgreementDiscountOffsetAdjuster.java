package com.acme.finance.credit.creditline.profile;

public record LegacyCreditLineAgreementDiscountOffsetAdjuster(double weight) implements LegacyCreditLineAgreementStep {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(LegacyCreditLineAgreement item, double value) {
        return value + item.getDiscount() * weight;
    }
}
