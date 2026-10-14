package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictApprovalChainSummaryCodePrefixRule(String prefix) implements StrictApprovalChainSummaryRule {
    @Override
    public List<String> check(StrictApprovalChainSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
