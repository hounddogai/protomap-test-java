package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CommitmentNoticeCodePrefixRule(String prefix) implements CommitmentNoticeRule {
    @Override
    public List<String> check(CommitmentNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
