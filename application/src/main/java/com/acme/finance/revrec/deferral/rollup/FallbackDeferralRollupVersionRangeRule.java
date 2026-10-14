package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public record FallbackDeferralRollupVersionRangeRule(int min, int max) implements FallbackDeferralRollupRule {
    @Override
    public List<String> check(FallbackDeferralRollup item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
