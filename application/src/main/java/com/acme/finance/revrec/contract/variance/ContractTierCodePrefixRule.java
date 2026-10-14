package com.acme.finance.revrec.contract.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ContractTierCodePrefixRule(String prefix) implements ContractTierRule {
    @Override
    public List<String> check(ContractTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
