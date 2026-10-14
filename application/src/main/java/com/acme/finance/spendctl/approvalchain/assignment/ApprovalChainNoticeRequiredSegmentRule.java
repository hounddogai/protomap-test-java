package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainNoticeRequiredSegmentRule(String message) implements ApprovalChainNoticeRule {
    @Override
    public List<String> check(ApprovalChainNotice item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
