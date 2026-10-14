package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public record BatchedLimitBreachAdjustmentPinnedGuardRule(int limit) implements BatchedLimitBreachAdjustmentRule {
    @Override
    public List<String> check(BatchedLimitBreachAdjustment item) {
        if (item.isPinned() && item.getRevision() > limit) {
            return new ArrayList<>(List.of(
                    String.format("revision %s exceeds %s while pinned", item.getRevision(), limit)));
        }
        return new ArrayList<>();
    }
}
