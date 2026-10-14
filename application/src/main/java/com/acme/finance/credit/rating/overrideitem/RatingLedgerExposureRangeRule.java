package com.acme.finance.credit.rating.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record RatingLedgerExposureRangeRule(double min, double max) implements RatingLedgerRule {
    @Override
    public List<String> check(RatingLedger item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
