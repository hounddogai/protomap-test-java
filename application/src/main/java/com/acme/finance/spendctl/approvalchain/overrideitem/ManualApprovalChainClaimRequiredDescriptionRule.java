package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ManualApprovalChainClaimRequiredDescriptionRule(String message) implements ManualApprovalChainClaimRule {
    @Override
    public List<String> check(ManualApprovalChainClaim item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
