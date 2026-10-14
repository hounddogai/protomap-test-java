package com.acme.finance.credit.rating.snapshot;

import java.util.ArrayList;
import java.util.List;

public record RatingSnapshotTimezoneLengthRule(int maxLength) implements RatingSnapshotRule {
    @Override
    public List<String> check(RatingSnapshot item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
