package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedApprovalChainSummaryCodePrefixRule(String prefix) implements CappedApprovalChainSummaryRule {
    @Override
    public List<String> check(CappedApprovalChainSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
