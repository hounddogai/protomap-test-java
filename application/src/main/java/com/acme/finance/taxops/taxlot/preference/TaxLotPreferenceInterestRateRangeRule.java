package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;
import java.util.List;

public record TaxLotPreferenceInterestRateRangeRule(double min, double max) implements TaxLotPreferenceRule {
    @Override
    public List<String> check(TaxLotPreference item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
