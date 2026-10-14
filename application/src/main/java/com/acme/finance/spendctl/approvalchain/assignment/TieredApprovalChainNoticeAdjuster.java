package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.List;

public record TieredApprovalChainNoticeAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ApprovalChainNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ApprovalChainNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
