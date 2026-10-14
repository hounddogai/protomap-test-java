package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxReturnTemplateRequiredCodeRule(String message) implements PendingTaxReturnTemplateRule {
    @Override
    public List<String> check(PendingTaxReturnTemplate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
