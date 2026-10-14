package com.acme.finance.fpna.driver.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalDriverNoticeCodePrefixRule(String prefix) implements GlobalDriverNoticeRule {
    @Override
    public List<String> check(GlobalDriverNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
