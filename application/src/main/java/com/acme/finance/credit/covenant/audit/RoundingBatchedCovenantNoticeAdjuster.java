package com.acme.finance.credit.covenant.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedCovenantNoticeAdjuster(double step) implements BatchedCovenantNoticeStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedCovenantNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
