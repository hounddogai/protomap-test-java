package com.acme.finance.closeops.elimination.eliminationpolicy;

public record EliminationAuditScoreOffsetAdjuster(double weight) implements EliminationAuditFactor {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(EliminationAudit item, double value) {
        return value + item.getScore() * weight;
    }
}
