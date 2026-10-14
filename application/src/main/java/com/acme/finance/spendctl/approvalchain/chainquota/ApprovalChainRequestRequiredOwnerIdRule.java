package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainRequestRequiredOwnerIdRule(String message) implements ApprovalChainRequestRule {
    @Override
    public List<String> check(ApprovalChainRequest item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
