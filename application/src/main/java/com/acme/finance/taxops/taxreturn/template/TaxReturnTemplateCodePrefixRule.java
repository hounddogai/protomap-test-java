package com.acme.finance.taxops.taxreturn.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxReturnTemplateCodePrefixRule(String prefix) implements TaxReturnTemplateRule {
    @Override
    public List<String> check(TaxReturnTemplate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
