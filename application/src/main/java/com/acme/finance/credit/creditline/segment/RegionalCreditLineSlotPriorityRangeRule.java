package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public record RegionalCreditLineSlotPriorityRangeRule(int min, int max) implements RegionalCreditLineSlotRule {
    @Override
    public List<String> check(RegionalCreditLineSlot item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
