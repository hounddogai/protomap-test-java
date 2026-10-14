package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public record DeferralBaselineVisibleGuardRule(int limit) implements DeferralBaselineRule {
    @Override
    public List<String> check(DeferralBaseline item) {
        if (item.isVisible() && item.getStartsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("starts at %s exceeds %s while visible", item.getStartsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
