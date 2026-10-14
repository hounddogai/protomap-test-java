package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalContractAllocationCodePrefixRule(String prefix) implements SeasonalContractAllocationRule {
    @Override
    public List<String> check(SeasonalContractAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
