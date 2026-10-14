package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RightOfUseVarianceCodePrefixRule(String prefix) implements RightOfUseVarianceRule {
    @Override
    public List<String> check(RightOfUseVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
