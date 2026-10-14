package com.acme.finance.revrec.contract.contractbundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedContractProfileCodePrefixRule(String prefix) implements BatchedContractProfileRule {
    @Override
    public List<String> check(BatchedContractProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
