package com.acme.finance.leasing.rightofuse.metric;

public record RightOfUseAgreementEndsAtOffsetAdjuster(double weight) implements RightOfUseAgreementModifier {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(RightOfUseAgreement item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
