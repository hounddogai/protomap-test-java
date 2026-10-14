package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingFundSlotCeilingRangeRule(double min, double max) implements PendingFundSlotRule {
    @Override
    public List<String> check(PendingFundSlot item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
