package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardCheckpointPrincipalRangeRule(double min, double max) implements PurchaseCardCheckpointRule {
    @Override
    public List<String> check(PurchaseCardCheckpoint item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
