package com.acme.finance.credit.rating.snapshot;

import java.util.ArrayList;
import java.util.List;

public record RatingSnapshotRequiredCurrencyRule(String message) implements RatingSnapshotRule {
    @Override
    public List<String> check(RatingSnapshot item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
