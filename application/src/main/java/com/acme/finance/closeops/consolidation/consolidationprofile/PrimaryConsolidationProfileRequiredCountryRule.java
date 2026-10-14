package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationProfileRequiredCountryRule(
        String message) implements PrimaryConsolidationProfileRule {
    @Override
    public List<String> check(PrimaryConsolidationProfile item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
