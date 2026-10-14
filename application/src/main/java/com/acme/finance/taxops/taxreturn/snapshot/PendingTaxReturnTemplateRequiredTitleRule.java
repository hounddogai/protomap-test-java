package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxReturnTemplateRequiredTitleRule(String message) implements PendingTaxReturnTemplateRule {
    @Override
    public List<String> check(PendingTaxReturnTemplate item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
