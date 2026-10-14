package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePurchaseCardBundleVisibleGuardRule(double limit) implements AdaptivePurchaseCardBundleRule {
    @Override
    public List<String> check(AdaptivePurchaseCardBundle item) {
        if (item.isVisible() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while visible", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
