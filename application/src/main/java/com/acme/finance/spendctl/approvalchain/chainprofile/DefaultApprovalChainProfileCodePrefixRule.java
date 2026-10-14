package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultApprovalChainProfileCodePrefixRule(String prefix) implements DefaultApprovalChainProfileRule {
    @Override
    public List<String> check(DefaultApprovalChainProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
