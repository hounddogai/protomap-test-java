package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public record LegacyApprovalChainSegmentRequiredLabelRule(String message) implements LegacyApprovalChainSegmentRule {
    @Override
    public List<String> check(LegacyApprovalChainSegment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
