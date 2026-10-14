package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ApprovalChainNoticeCodePrefixRule(String prefix) implements ApprovalChainNoticeRule {
    @Override
    public List<String> check(ApprovalChainNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
