package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public record SeasonalTaxReturnTemplateCodeLengthRule(int maxLength) implements SeasonalTaxReturnTemplateRule {
    @Override
    public List<String> check(SeasonalTaxReturnTemplate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
