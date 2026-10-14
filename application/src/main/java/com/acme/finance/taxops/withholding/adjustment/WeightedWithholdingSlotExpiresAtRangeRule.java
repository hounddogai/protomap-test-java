package com.acme.finance.taxops.withholding.adjustment;

import java.util.ArrayList;
import java.util.List;

public record WeightedWithholdingSlotExpiresAtRangeRule(int min, int max) implements WeightedWithholdingSlotRule {
    @Override
    public List<String> check(WeightedWithholdingSlot item) {
        int value = item.getExpiresAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("expires at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("expires at %s is above %s", value, max));
        }
        return problems;
    }
}
