package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainDigestRequiredCodeRule(String message) implements ApprovalChainDigestRule {
    @Override
    public List<String> check(ApprovalChainDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
