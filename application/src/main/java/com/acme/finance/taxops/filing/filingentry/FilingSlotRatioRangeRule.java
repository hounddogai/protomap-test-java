package com.acme.finance.taxops.filing.filingentry;

import java.util.ArrayList;
import java.util.List;

public record FilingSlotRatioRangeRule(double min, double max) implements FilingSlotRule {
    @Override
    public List<String> check(FilingSlot item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
