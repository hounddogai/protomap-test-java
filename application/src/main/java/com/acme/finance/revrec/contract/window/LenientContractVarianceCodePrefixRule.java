package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientContractVarianceCodePrefixRule(String prefix) implements LenientContractVarianceRule {
    @Override
    public List<String> check(LenientContractVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
