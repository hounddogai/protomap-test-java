package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyApprovalChainSegmentCodePrefixRule(String prefix) implements LegacyApprovalChainSegmentRule {
    @Override
    public List<String> check(LegacyApprovalChainSegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
