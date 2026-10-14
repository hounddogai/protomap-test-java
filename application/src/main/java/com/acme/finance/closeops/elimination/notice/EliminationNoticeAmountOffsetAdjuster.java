package com.acme.finance.closeops.elimination.notice;

public record EliminationNoticeAmountOffsetAdjuster(double weight) implements EliminationNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(EliminationNotice item, double value) {
        return value + item.getAmount() * weight;
    }
}
