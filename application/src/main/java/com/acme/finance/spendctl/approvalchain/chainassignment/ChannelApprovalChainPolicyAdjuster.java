package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.Map;

public record ChannelApprovalChainPolicyAdjuster(Map<String, Double> factors) implements ApprovalChainPolicyFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(ApprovalChainPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
