package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;

public record AllocationManifestAmountRangeRule(double min, double max) implements AllocationManifestRule {
    @Override
    public List<String> check(AllocationManifest item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
