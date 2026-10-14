package com.acme.finance.taxops.withholding.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WithholdingNoticeCodePrefixRule(String prefix) implements WithholdingNoticeRule {
    @Override
    public List<String> check(WithholdingNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
