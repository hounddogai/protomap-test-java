package com.acme.finance.taxops.taxreturn.template;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnTemplateCurrencyLengthRule(int maxLength) implements TaxReturnTemplateRule {
    @Override
    public List<String> check(TaxReturnTemplate item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
