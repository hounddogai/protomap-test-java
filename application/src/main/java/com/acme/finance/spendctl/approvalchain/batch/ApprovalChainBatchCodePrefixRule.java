package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ApprovalChainBatchCodePrefixRule(String prefix) implements ApprovalChainBatchRule {
    @Override
    public List<String> check(ApprovalChainBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
