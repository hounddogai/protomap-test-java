package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public record CommitmentPreferenceAttemptsRangeRule(int min, int max) implements CommitmentPreferenceRule {
    @Override
    public List<String> check(CommitmentPreference item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
