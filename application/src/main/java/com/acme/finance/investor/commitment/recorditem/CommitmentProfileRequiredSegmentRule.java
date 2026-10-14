package com.acme.finance.investor.commitment.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CommitmentProfileRequiredSegmentRule(String message) implements CommitmentProfileRule {
    @Override
    public List<String> check(CommitmentProfile item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
