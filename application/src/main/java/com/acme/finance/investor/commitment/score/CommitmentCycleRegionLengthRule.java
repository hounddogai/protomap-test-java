package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public record CommitmentCycleRegionLengthRule(int maxLength) implements CommitmentCycleRule {
    @Override
    public List<String> check(CommitmentCycle item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
