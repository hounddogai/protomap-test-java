package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnManifestRequiredUnitRule(String message) implements TaxReturnManifestRule {
    @Override
    public List<String> check(TaxReturnManifest item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
