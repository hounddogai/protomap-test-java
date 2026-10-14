package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;

public record BatchedCashPositionRequestVisibleGuardRule(int limit) implements BatchedCashPositionRequestRule {
    @Override
    public List<String> check(BatchedCashPositionRequest item) {
        if (item.isVisible() && item.getExpiresAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("expires at %s exceeds %s while visible", item.getExpiresAt(), limit)));
        }
        return new ArrayList<>();
    }
}
