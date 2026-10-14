package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public record SeasonalTaxReturnTemplateRegionLengthRule(int maxLength) implements SeasonalTaxReturnTemplateRule {
    @Override
    public List<String> check(SeasonalTaxReturnTemplate item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
