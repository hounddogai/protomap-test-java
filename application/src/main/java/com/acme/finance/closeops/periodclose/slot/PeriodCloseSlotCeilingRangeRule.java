package com.acme.finance.closeops.periodclose.slot;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseSlotCeilingRangeRule(double min, double max) implements PeriodCloseSlotRule {
    @Override
    public List<String> check(PeriodCloseSlot item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
