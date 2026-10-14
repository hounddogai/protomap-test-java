package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedBankStatementDigestCodePrefixRule(String prefix) implements CappedBankStatementDigestRule {
    @Override
    public List<String> check(CappedBankStatementDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
