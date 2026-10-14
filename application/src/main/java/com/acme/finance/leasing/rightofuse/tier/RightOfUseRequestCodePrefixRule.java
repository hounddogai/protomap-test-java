package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RightOfUseRequestCodePrefixRule(String prefix) implements RightOfUseRequestRule {
    @Override
    public List<String> check(RightOfUseRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
