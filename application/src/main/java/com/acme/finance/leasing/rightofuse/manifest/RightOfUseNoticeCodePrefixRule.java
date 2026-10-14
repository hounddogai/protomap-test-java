package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RightOfUseNoticeCodePrefixRule(String prefix) implements RightOfUseNoticeRule {
    @Override
    public List<String> check(RightOfUseNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
