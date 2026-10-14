package com.acme.finance.taxops.provision.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalProvisionExceptionCodePrefixRule(String prefix) implements RegionalProvisionExceptionRule {
    @Override
    public List<String> check(RegionalProvisionException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
