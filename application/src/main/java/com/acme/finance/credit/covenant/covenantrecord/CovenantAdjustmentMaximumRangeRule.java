package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.List;

public record CovenantAdjustmentMaximumRangeRule(double min, double max) implements CovenantAdjustmentRule {
    @Override
    public List<String> check(CovenantAdjustment item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
