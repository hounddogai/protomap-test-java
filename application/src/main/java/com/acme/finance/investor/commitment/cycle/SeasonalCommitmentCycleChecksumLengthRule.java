package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCommitmentCycleChecksumLengthRule(int maxLength) implements SeasonalCommitmentCycleRule {
    @Override
    public List<String> check(SeasonalCommitmentCycle item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
