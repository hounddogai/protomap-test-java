package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public record WithholdingSnapshotPrincipalRangeRule(double min, double max) implements WithholdingSnapshotRule {
    @Override
    public List<String> check(WithholdingSnapshot item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
