package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ApprovalChainCheckpointCodePrefixRule(String prefix) implements ApprovalChainCheckpointRule {
    @Override
    public List<String> check(ApprovalChainCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
