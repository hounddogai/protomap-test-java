package com.acme.finance.taxops.taxreturn.template;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnTemplateRequiredCostCenterRule(String message) implements TaxReturnTemplateRule {
    @Override
    public List<String> check(TaxReturnTemplate item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
