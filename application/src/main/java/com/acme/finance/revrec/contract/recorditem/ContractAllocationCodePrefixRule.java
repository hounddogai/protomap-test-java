package com.acme.finance.revrec.contract.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ContractAllocationCodePrefixRule(String prefix) implements ContractAllocationRule {
    @Override
    public List<String> check(ContractAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
