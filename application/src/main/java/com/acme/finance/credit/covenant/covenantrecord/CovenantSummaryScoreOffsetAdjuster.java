package com.acme.finance.credit.covenant.covenantrecord;

public record CovenantSummaryScoreOffsetAdjuster(double weight) implements CovenantSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(CovenantSummary item, double value) {
        return value + item.getScore() * weight;
    }
}
