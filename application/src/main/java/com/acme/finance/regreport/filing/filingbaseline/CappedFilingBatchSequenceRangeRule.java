package com.acme.finance.regreport.filing.filingbaseline;

import java.util.ArrayList;
import java.util.List;

public record CappedFilingBatchSequenceRangeRule(int min, int max) implements CappedFilingBatchRule {
    @Override
    public List<String> check(CappedFilingBatch item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
