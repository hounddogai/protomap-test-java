package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record ManualAmortizationProfileSequenceRangeRule(int min, int max) implements ManualAmortizationProfileRule {
    @Override
    public List<String> check(ManualAmortizationProfile item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
