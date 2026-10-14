package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ContractScoreCodePrefixRule(String prefix) implements ContractScoreRule {
    @Override
    public List<String> check(ContractScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
