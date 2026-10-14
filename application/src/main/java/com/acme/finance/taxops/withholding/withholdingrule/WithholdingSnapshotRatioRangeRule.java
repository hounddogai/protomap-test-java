package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public record WithholdingSnapshotRatioRangeRule(double min, double max) implements WithholdingSnapshotRule {
    @Override
    public List<String> check(WithholdingSnapshot item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
