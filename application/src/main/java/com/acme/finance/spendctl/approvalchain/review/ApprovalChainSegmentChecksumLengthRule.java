package com.acme.finance.spendctl.approvalchain.review;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainSegmentChecksumLengthRule(int maxLength) implements ApprovalChainSegmentRule {
    @Override
    public List<String> check(ApprovalChainSegment item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
