package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;

public record ManualVarianceManifestBudgetRangeRule(double min, double max) implements ManualVarianceManifestRule {
    @Override
    public List<String> check(ManualVarianceManifest item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
