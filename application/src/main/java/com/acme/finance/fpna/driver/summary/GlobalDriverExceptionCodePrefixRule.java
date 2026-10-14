package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalDriverExceptionCodePrefixRule(String prefix) implements GlobalDriverExceptionRule {
    @Override
    public List<String> check(GlobalDriverException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
