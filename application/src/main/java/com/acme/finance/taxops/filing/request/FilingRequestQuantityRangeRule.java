package com.acme.finance.taxops.filing.request;

import java.util.ArrayList;
import java.util.List;

public record FilingRequestQuantityRangeRule(int min, int max) implements FilingRequestRule {
    @Override
    public List<String> check(FilingRequest item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
