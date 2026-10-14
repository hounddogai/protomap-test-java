package com.acme.finance.taxops.taxlot.request;

import java.util.ArrayList;
import java.util.List;

public record TaxLotRequestExpiresAtRangeRule(int min, int max) implements TaxLotRequestRule {
    @Override
    public List<String> check(TaxLotRequest item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
