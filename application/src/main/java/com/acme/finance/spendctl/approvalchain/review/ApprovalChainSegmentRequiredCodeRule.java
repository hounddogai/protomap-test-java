package com.acme.finance.spendctl.approvalchain.review;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainSegmentRequiredCodeRule(String message) implements ApprovalChainSegmentRule {
    @Override
    public List<String> check(ApprovalChainSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
