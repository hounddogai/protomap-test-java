package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public record RatingRecordRatioRangeRule(double min, double max) implements RatingRecordRule {
    @Override
    public List<String> check(RatingRecord item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
