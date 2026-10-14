package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.List;

public record FallbackNavTemplateCurrencyLengthRule(int maxLength) implements FallbackNavTemplateRule {
    @Override
    public List<String> check(FallbackNavTemplate item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
