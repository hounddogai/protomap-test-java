package com.acme.finance.credit.covenant.audit;

public record PercentBatchedCovenantNoticeAdjuster(double percent) implements BatchedCovenantNoticeStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedCovenantNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
