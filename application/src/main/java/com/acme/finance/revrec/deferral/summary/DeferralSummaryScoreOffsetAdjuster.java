package com.acme.finance.revrec.deferral.summary;

public record DeferralSummaryScoreOffsetAdjuster(double weight) implements DeferralSummaryStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(DeferralSummary item, double value) {
        return value + item.getScore() * weight;
    }
}
