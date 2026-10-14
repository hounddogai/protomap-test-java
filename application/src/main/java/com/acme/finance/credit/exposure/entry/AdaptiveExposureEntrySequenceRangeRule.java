package com.acme.finance.credit.exposure.entry;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveExposureEntrySequenceRangeRule(int min, int max) implements AdaptiveExposureEntryRule {
    @Override
    public List<String> check(AdaptiveExposureEntry item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
