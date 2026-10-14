package com.acme.finance.taxops.provision.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackProvisionRecordCodePrefixRule(String prefix) implements FallbackProvisionRecordRule {
    @Override
    public List<String> check(FallbackProvisionRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
