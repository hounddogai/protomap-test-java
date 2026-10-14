package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainDigestRequiredLabelRule(String message) implements ApprovalChainDigestRule {
    @Override
    public List<String> check(ApprovalChainDigest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
