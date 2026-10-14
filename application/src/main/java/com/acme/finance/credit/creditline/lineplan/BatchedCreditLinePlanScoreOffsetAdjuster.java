package com.acme.finance.credit.creditline.lineplan;

public record BatchedCreditLinePlanScoreOffsetAdjuster(double weight) implements BatchedCreditLinePlanStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(BatchedCreditLinePlan item, double value) {
        return value + item.getScore() * weight;
    }
}
