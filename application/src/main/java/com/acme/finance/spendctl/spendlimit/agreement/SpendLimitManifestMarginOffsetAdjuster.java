package com.acme.finance.spendctl.spendlimit.agreement;

public record SpendLimitManifestMarginOffsetAdjuster(double weight) implements SpendLimitManifestStep {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(SpendLimitManifest item, double value) {
        return value + item.getMargin() * weight;
    }
}
