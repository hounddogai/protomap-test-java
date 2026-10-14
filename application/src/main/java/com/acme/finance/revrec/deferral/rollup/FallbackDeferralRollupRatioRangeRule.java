package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public record FallbackDeferralRollupRatioRangeRule(double min, double max) implements FallbackDeferralRollupRule {
    @Override
    public List<String> check(FallbackDeferralRollup item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
