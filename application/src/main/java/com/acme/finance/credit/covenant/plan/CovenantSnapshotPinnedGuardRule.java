package com.acme.finance.credit.covenant.plan;

import java.util.ArrayList;
import java.util.List;

public record CovenantSnapshotPinnedGuardRule(double limit) implements CovenantSnapshotRule {
    @Override
    public List<String> check(CovenantSnapshot item) {
        if (item.isPinned() && item.getDiscount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("discount %s exceeds %s while pinned", item.getDiscount(), limit)));
        }
        return new ArrayList<>();
    }
}
