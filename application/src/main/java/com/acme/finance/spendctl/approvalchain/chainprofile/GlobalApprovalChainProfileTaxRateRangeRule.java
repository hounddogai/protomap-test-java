package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public record GlobalApprovalChainProfileTaxRateRangeRule(
        double min,
        double max) implements GlobalApprovalChainProfileRule {
    @Override
    public List<String> check(GlobalApprovalChainProfile item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
