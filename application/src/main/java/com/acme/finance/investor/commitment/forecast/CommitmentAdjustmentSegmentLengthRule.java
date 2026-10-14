package com.acme.finance.investor.commitment.forecast;

import java.util.ArrayList;
import java.util.List;

public record CommitmentAdjustmentSegmentLengthRule(int maxLength) implements CommitmentAdjustmentRule {
    @Override
    public List<String> check(CommitmentAdjustment item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
