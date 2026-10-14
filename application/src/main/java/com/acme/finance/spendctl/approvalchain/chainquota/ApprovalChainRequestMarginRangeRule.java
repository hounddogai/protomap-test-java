package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainRequestMarginRangeRule(double min, double max) implements ApprovalChainRequestRule {
    @Override
    public List<String> check(ApprovalChainRequest item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
