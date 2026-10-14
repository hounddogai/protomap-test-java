package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public record RegionalBillingEstimateVisibleGuardRule(double limit) implements RegionalBillingEstimateRule {
    @Override
    public List<String> check(RegionalBillingEstimate item) {
        if (item.isVisible() && item.getRatio() > limit) {
            return new ArrayList<>(List.of(String.format("ratio %s exceeds %s while visible", item.getRatio(), limit)));
        }
        return new ArrayList<>();
    }
}
