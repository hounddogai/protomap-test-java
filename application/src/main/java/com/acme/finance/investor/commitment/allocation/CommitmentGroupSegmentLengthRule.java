package com.acme.finance.investor.commitment.allocation;

import java.util.ArrayList;
import java.util.List;

public record CommitmentGroupSegmentLengthRule(int maxLength) implements CommitmentGroupRule {
    @Override
    public List<String> check(CommitmentGroup item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
