package com.acme.finance.revrec.contract.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientContractBundleCodePrefixRule(String prefix) implements LenientContractBundleRule {
    @Override
    public List<String> check(LenientContractBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
