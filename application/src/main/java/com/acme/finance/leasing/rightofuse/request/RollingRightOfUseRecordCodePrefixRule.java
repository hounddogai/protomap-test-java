package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingRightOfUseRecordCodePrefixRule(String prefix) implements RollingRightOfUseRecordRule {
    @Override
    public List<String> check(RollingRightOfUseRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
