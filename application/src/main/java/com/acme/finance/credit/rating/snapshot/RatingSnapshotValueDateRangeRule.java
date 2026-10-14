package com.acme.finance.credit.rating.snapshot;

import java.util.ArrayList;
import java.util.List;

public record RatingSnapshotValueDateRangeRule(int min, int max) implements RatingSnapshotRule {
    @Override
    public List<String> check(RatingSnapshot item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
