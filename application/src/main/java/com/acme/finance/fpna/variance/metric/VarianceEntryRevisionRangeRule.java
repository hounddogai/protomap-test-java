package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;

public record VarianceEntryRevisionRangeRule(int min, int max) implements VarianceEntryRule {
    @Override
    public List<String> check(VarianceEntry item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
