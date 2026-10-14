package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public record SeasonalTaxReturnTemplateRequiredRegionRule(String message) implements SeasonalTaxReturnTemplateRule {
    @Override
    public List<String> check(SeasonalTaxReturnTemplate item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
