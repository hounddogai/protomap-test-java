package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyTaxReturnWindowStartsAtRangeRule(int min, int max) implements LegacyTaxReturnWindowRule {
    @Override
    public List<String> check(LegacyTaxReturnWindow item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
