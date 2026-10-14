package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public record TieredStatutoryReturnVarianceVisibleGuardRule(int limit) implements TieredStatutoryReturnVarianceRule {
    @Override
    public List<String> check(TieredStatutoryReturnVariance item) {
        if (item.isVisible() && item.getExpiresAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("expires at %s exceeds %s while visible", item.getExpiresAt(), limit)));
        }
        return new ArrayList<>();
    }
}
