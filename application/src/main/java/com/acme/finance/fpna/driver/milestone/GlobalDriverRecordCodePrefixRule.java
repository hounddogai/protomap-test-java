package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalDriverRecordCodePrefixRule(String prefix) implements GlobalDriverRecordRule {
    @Override
    public List<String> check(GlobalDriverRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
