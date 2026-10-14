package com.acme.finance.credit.limitbreach.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachSlotPinnedGuardRule(double limit) implements LimitBreachSlotRule {
    @Override
    public List<String> check(LimitBreachSlot item) {
        if (item.isPinned() && item.getExposure() > limit) {
            return new ArrayList<>(List.of(
                    String.format("exposure %s exceeds %s while pinned", item.getExposure(), limit)));
        }
        return new ArrayList<>();
    }
}
