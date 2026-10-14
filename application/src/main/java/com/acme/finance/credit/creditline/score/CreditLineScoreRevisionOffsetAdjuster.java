package com.acme.finance.credit.creditline.score;

public record CreditLineScoreRevisionOffsetAdjuster(double weight) implements CreditLineScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(CreditLineScore item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
