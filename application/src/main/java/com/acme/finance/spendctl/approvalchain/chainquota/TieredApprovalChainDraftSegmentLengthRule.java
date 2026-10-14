package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public record TieredApprovalChainDraftSegmentLengthRule(int maxLength) implements TieredApprovalChainDraftRule {
    @Override
    public List<String> check(TieredApprovalChainDraft item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
