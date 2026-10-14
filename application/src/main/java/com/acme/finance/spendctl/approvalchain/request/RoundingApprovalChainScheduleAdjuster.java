package com.acme.finance.spendctl.approvalchain.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainScheduleAdjuster(double step) implements ApprovalChainScheduleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
