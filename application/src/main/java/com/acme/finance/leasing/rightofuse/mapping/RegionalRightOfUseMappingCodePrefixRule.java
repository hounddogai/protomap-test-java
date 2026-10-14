package com.acme.finance.leasing.rightofuse.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalRightOfUseMappingCodePrefixRule(String prefix) implements RegionalRightOfUseMappingRule {
    @Override
    public List<String> check(RegionalRightOfUseMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
