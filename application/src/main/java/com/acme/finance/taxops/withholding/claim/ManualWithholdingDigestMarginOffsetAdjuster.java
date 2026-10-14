package com.acme.finance.taxops.withholding.claim;

public record ManualWithholdingDigestMarginOffsetAdjuster(double weight) implements ManualWithholdingDigestStep {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(ManualWithholdingDigest item, double value) {
        return value + item.getMargin() * weight;
    }
}
