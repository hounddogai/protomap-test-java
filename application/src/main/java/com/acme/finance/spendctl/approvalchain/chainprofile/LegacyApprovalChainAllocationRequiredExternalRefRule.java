package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public record LegacyApprovalChainAllocationRequiredExternalRefRule(
        String message) implements LegacyApprovalChainAllocationRule {
    @Override
    public List<String> check(LegacyApprovalChainAllocation item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
