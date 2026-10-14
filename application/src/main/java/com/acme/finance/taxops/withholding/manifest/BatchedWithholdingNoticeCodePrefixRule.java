package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedWithholdingNoticeCodePrefixRule(String prefix) implements BatchedWithholdingNoticeRule {
    @Override
    public List<String> check(BatchedWithholdingNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
