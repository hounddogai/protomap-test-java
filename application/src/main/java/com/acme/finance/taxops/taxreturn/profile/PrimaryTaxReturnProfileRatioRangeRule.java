package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryTaxReturnProfileRatioRangeRule(double min, double max) implements PrimaryTaxReturnProfileRule {
    @Override
    public List<String> check(PrimaryTaxReturnProfile item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
