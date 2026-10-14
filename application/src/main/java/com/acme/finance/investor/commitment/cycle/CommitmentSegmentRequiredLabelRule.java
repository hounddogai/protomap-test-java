package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public record CommitmentSegmentRequiredLabelRule(String message) implements CommitmentSegmentRule {
    @Override
    public List<String> check(CommitmentSegment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
