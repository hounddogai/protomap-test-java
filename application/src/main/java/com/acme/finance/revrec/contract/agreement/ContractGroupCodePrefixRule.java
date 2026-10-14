package com.acme.finance.revrec.contract.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ContractGroupCodePrefixRule(String prefix) implements ContractGroupRule {
    @Override
    public List<String> check(ContractGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
