package com.acme.finance.spendctl.spendlimit.agreement;

public record SpendLimitAgreementMarginOffsetAdjuster(double weight) implements SpendLimitAgreementStep {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(SpendLimitAgreement item, double value) {
        return value + item.getMargin() * weight;
    }
}
