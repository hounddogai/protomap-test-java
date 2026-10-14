package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record RatingRollupArchivedGuardRule(double limit) implements RatingRollupRule {
    @Override
    public List<String> check(RatingRollup item) {
        if (item.isArchived() && item.getFxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("fx rate %s exceeds %s while archived", item.getFxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
