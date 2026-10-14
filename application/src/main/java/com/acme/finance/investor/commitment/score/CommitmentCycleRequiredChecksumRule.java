package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public record CommitmentCycleRequiredChecksumRule(String message) implements CommitmentCycleRule {
    @Override
    public List<String> check(CommitmentCycle item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
