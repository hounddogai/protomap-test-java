package com.acme.finance.spendctl.approvalchain.request;

import java.util.List;

public record TieredApprovalChainScheduleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ApprovalChainScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ApprovalChainSchedule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
