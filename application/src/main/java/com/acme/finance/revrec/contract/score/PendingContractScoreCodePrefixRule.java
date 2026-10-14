package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingContractScoreCodePrefixRule(String prefix) implements PendingContractScoreRule {
    @Override
    public List<String> check(PendingContractScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
