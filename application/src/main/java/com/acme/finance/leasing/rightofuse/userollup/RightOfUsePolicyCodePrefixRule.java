package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RightOfUsePolicyCodePrefixRule(String prefix) implements RightOfUsePolicyRule {
    @Override
    public List<String> check(RightOfUsePolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
