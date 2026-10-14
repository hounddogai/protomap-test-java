package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public record GlobalApprovalChainProfileMinimumRangeRule(
        double min,
        double max) implements GlobalApprovalChainProfileRule {
    @Override
    public List<String> check(GlobalApprovalChainProfile item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
