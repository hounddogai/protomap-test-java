package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardDigestCeilingRangeRule(double min, double max) implements PurchaseCardDigestRule {
    @Override
    public List<String> check(PurchaseCardDigest item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
