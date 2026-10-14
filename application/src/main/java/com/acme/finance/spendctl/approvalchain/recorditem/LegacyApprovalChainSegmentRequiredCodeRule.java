package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public record LegacyApprovalChainSegmentRequiredCodeRule(String message) implements LegacyApprovalChainSegmentRule {
    @Override
    public List<String> check(LegacyApprovalChainSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
