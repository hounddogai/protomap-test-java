package com.acme.finance.taxops.taxreturn.template;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnTemplateRequiredCodeRule(String message) implements TaxReturnTemplateRule {
    @Override
    public List<String> check(TaxReturnTemplate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
