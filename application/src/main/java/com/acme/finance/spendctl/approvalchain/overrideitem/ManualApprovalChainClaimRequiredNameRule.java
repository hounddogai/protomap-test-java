package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ManualApprovalChainClaimRequiredNameRule(String message) implements ManualApprovalChainClaimRule {
    @Override
    public List<String> check(ManualApprovalChainClaim item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
