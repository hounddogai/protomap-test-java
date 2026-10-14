package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxLotCyclePinnedGuardRule(int limit) implements PendingTaxLotCycleRule {
    @Override
    public List<String> check(PendingTaxLotCycle item) {
        if (item.isPinned() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while pinned", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
