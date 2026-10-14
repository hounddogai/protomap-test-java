package com.acme.finance.leasing.amortization.amortizationdraft;

public record LegacyAmortizationRecordScoreOffsetAdjuster(double weight) implements LegacyAmortizationRecordAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(LegacyAmortizationRecord item, double value) {
        return value + item.getScore() * weight;
    }
}
