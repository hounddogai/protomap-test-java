package com.acme.finance.spendctl.spendlimit.exception;

public record SpendLimitAuditGraceDaysOffsetAdjuster(double weight) implements SpendLimitAuditAdjuster {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(SpendLimitAudit item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
