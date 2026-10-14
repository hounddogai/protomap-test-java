package com.acme.finance.revrec.contract.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ContractEstimateCodePrefixRule(String prefix) implements ContractEstimateRule {
    @Override
    public List<String> check(ContractEstimate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
