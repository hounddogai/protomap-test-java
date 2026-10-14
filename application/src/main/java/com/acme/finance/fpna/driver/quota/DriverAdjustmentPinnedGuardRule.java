package com.acme.finance.fpna.driver.quota;

import java.util.ArrayList;
import java.util.List;

public record DriverAdjustmentPinnedGuardRule(int limit) implements DriverAdjustmentRule {
    @Override
    public List<String> check(DriverAdjustment item) {
        if (item.isPinned() && item.getGraceDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("grace days %s exceeds %s while pinned", item.getGraceDays(), limit)));
        }
        return new ArrayList<>();
    }
}
