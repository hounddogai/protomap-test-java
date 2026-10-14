package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public record WithholdingPolicyQuantityRangeRule(int min, int max) implements WithholdingPolicyRule {
    @Override
    public List<String> check(WithholdingPolicy item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
