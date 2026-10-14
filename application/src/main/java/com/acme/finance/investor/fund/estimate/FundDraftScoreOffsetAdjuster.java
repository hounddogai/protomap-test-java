package com.acme.finance.investor.fund.estimate;

public record FundDraftScoreOffsetAdjuster(double weight) implements FundDraftModifier {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(FundDraft item, double value) {
        return value + item.getScore() * weight;
    }
}
