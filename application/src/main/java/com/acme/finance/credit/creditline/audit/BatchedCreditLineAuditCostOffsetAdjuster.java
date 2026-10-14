package com.acme.finance.credit.creditline.audit;

public record BatchedCreditLineAuditCostOffsetAdjuster(double weight) implements BatchedCreditLineAuditStep {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(BatchedCreditLineAudit item, double value) {
        return value + item.getCost() * weight;
    }
}
