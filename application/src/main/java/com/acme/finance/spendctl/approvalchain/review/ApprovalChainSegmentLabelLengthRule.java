package com.acme.finance.spendctl.approvalchain.review;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainSegmentLabelLengthRule(int maxLength) implements ApprovalChainSegmentRule {
    @Override
    public List<String> check(ApprovalChainSegment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
