package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;

public record RollingStandalonePriceScorePinnedGuardRule(int limit) implements RollingStandalonePriceScoreRule {
    @Override
    public List<String> check(RollingStandalonePriceScore item) {
        if (item.isPinned() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while pinned", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
