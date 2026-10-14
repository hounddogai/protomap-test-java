package com.acme.finance.revrec.standaloneprice.draft;

import java.util.ArrayList;
import java.util.List;

public record RollingStandalonePriceGroupVisibleGuardRule(int limit) implements RollingStandalonePriceGroupRule {
    @Override
    public List<String> check(RollingStandalonePriceGroup item) {
        if (item.isVisible() && item.getGraceDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("grace days %s exceeds %s while visible", item.getGraceDays(), limit)));
        }
        return new ArrayList<>();
    }
}
