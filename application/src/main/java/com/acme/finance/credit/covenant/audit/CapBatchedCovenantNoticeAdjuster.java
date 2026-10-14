package com.acme.finance.credit.covenant.audit;

public record CapBatchedCovenantNoticeAdjuster(double cap) implements BatchedCovenantNoticeStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedCovenantNotice item, double value) {
        return Math.min(value, cap);
    }
}
