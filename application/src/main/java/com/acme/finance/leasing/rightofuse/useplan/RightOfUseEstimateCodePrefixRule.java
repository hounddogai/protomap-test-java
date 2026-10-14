package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RightOfUseEstimateCodePrefixRule(String prefix) implements RightOfUseEstimateRule {
    @Override
    public List<String> check(RightOfUseEstimate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
