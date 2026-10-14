package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryTaxReturnProfileRequiredTitleRule(String message) implements PrimaryTaxReturnProfileRule {
    @Override
    public List<String> check(PrimaryTaxReturnProfile item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
