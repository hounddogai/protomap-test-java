package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardPolicySequenceRangeRule(int min, int max) implements PurchaseCardPolicyRule {
    @Override
    public List<String> check(PurchaseCardPolicy item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
