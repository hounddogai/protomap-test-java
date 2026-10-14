package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public record TieredDeferralRollupRateRangeRule(double min, double max) implements TieredDeferralRollupRule {
    @Override
    public List<String> check(TieredDeferralRollup item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
