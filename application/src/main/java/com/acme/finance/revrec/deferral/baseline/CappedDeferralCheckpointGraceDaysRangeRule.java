package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralCheckpointGraceDaysRangeRule(int min, int max) implements CappedDeferralCheckpointRule {
    @Override
    public List<String> check(CappedDeferralCheckpoint item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
