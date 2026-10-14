package com.acme.finance.cashmgmt.sweep.score;

import java.util.ArrayList;
import java.util.List;

public record WeightedSweepVarianceArchivedGuardRule(int limit) implements WeightedSweepVarianceRule {
    @Override
    public List<String> check(WeightedSweepVariance item) {
        if (item.isArchived() && item.getBookingDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("booking date %s exceeds %s while archived", item.getBookingDate(), limit)));
        }
        return new ArrayList<>();
    }
}
