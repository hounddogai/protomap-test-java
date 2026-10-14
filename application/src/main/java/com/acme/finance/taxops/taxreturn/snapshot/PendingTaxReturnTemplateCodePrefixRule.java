package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingTaxReturnTemplateCodePrefixRule(String prefix) implements PendingTaxReturnTemplateRule {
    @Override
    public List<String> check(PendingTaxReturnTemplate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
