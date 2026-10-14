package com.acme.finance.revrec.contract.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ContractBatchCodePrefixRule(String prefix) implements ContractBatchRule {
    @Override
    public List<String> check(ContractBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
