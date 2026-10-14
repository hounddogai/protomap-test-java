package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public record LegacyApprovalChainAllocationVersionRangeRule(
        int min,
        int max) implements LegacyApprovalChainAllocationRule {
    @Override
    public List<String> check(LegacyApprovalChainAllocation item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
