package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;
import java.util.List;

public record PrimaryTaxLotThresholdCountryLengthRule(int maxLength) implements PrimaryTaxLotThresholdRule {
    @Override
    public List<String> check(PrimaryTaxLotThreshold item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
