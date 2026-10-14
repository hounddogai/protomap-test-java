package com.acme.finance.spendctl.approvalchain.request;

import java.util.ArrayList;
import java.util.List;

public record CappedApprovalChainRequestRequiredCodeRule(String message) implements CappedApprovalChainRequestRule {
    @Override
    public List<String> check(CappedApprovalChainRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
