package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public record WeightedPurchaseCardBundleApprovedGuardRule(double limit) implements WeightedPurchaseCardBundleRule {
    @Override
    public List<String> check(WeightedPurchaseCardBundle item) {
        if (item.isApproved() && item.getMinimum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("minimum %s exceeds %s while approved", item.getMinimum(), limit)));
        }
        return new ArrayList<>();
    }
}
