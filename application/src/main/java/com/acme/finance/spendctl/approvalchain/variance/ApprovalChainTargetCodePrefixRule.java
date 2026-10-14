package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ApprovalChainTargetCodePrefixRule(String prefix) implements ApprovalChainTargetRule {
    @Override
    public List<String> check(ApprovalChainTarget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
