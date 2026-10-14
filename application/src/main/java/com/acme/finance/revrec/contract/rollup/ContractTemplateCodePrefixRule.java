package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ContractTemplateCodePrefixRule(String prefix) implements ContractTemplateRule {
    @Override
    public List<String> check(ContractTemplate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
