package com.acme.finance.closeops.accrual.digest;

public record LenientAccrualDigestScoreOffsetAdjuster(double weight) implements LenientAccrualDigestStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(LenientAccrualDigest item, double value) {
        return value + item.getScore() * weight;
    }
}
