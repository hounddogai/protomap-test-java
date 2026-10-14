package com.acme.finance.revrec.contract.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveContractRecordCodePrefixRule(String prefix) implements AdaptiveContractRecordRule {
    @Override
    public List<String> check(AdaptiveContractRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
