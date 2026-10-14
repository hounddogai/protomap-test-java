package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;

public record GlobalDeferralBatchVisibleGuardRule(int limit) implements GlobalDeferralBatchRule {
    @Override
    public List<String> check(GlobalDeferralBatch item) {
        if (item.isVisible() && item.getUpdatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("updated at %s exceeds %s while visible", item.getUpdatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
