package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledApprovalChainProfileAdjuster(
        double step) implements ScheduledApprovalChainProfileModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledApprovalChainProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
