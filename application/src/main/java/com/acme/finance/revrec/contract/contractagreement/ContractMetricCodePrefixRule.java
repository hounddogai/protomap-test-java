package com.acme.finance.revrec.contract.contractagreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ContractMetricCodePrefixRule(String prefix) implements ContractMetricRule {
    @Override
    public List<String> check(ContractMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
