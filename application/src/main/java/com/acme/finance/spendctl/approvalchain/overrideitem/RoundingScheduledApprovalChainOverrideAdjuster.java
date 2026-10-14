package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledApprovalChainOverrideAdjuster(
        double step) implements ScheduledApprovalChainOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledApprovalChainOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
