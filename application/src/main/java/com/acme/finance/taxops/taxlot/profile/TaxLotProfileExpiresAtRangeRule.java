package com.acme.finance.taxops.taxlot.profile;

import java.util.ArrayList;
import java.util.List;

public record TaxLotProfileExpiresAtRangeRule(int min, int max) implements TaxLotProfileRule {
    @Override
    public List<String> check(TaxLotProfile item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
