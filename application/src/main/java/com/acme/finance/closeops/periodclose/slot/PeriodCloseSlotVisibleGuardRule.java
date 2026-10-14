package com.acme.finance.closeops.periodclose.slot;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseSlotVisibleGuardRule(double limit) implements PeriodCloseSlotRule {
    @Override
    public List<String> check(PeriodCloseSlot item) {
        if (item.isVisible() && item.getCeiling() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ceiling %s exceeds %s while visible", item.getCeiling(), limit)));
        }
        return new ArrayList<>();
    }
}
