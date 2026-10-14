package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.List;

public record TieredApprovalChainSlotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ApprovalChainSlotStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ApprovalChainSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
