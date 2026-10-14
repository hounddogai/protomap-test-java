package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record RegionalTaxReturnProfileWeightRangeRule(double min, double max) implements RegionalTaxReturnProfileRule {
    @Override
    public List<String> check(RegionalTaxReturnProfile item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
