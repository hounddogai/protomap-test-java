package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceScheduleVisibleGuardRule(int limit) implements StandalonePriceScheduleRule {
    @Override
    public List<String> check(StandalonePriceSchedule item) {
        if (item.isVisible() && item.getSequence() > limit) {
            return new ArrayList<>(List.of(
                    String.format("sequence %s exceeds %s while visible", item.getSequence(), limit)));
        }
        return new ArrayList<>();
    }
}
