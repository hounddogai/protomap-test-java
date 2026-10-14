package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedApprovalChainCheckpointCodePrefixRule(String prefix) implements CappedApprovalChainCheckpointRule {
    @Override
    public List<String> check(CappedApprovalChainCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
