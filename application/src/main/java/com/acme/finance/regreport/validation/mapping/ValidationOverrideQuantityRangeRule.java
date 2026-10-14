package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.List;

public record ValidationOverrideQuantityRangeRule(int min, int max) implements ValidationOverrideRule {
    @Override
    public List<String> check(ValidationOverride item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
