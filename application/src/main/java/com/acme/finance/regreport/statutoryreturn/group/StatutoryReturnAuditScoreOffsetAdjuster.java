package com.acme.finance.regreport.statutoryreturn.group;

public record StatutoryReturnAuditScoreOffsetAdjuster(double weight) implements StatutoryReturnAuditFactor {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnAudit item, double value) {
        return value + item.getScore() * weight;
    }
}
