package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualContractAllocationCodePrefixRule(String prefix) implements ManualContractAllocationRule {
    @Override
    public List<String> check(ManualContractAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
