package com.acme.finance.leasing.rightofuse.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RightOfUseRollupCodePrefixRule(String prefix) implements RightOfUseRollupRule {
    @Override
    public List<String> check(RightOfUseRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
