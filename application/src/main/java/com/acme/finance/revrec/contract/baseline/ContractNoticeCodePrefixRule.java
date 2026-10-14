package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ContractNoticeCodePrefixRule(String prefix) implements ContractNoticeRule {
    @Override
    public List<String> check(ContractNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
