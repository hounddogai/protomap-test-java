package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultPurchaseCardPreferenceSequenceRangeRule(
        int min,
        int max) implements DefaultPurchaseCardPreferenceRule {
    @Override
    public List<String> check(DefaultPurchaseCardPreference item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
