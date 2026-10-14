package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public record SeasonalTaxReturnTemplateExternalRefLengthRule(int maxLength) implements SeasonalTaxReturnTemplateRule {
    @Override
    public List<String> check(SeasonalTaxReturnTemplate item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
