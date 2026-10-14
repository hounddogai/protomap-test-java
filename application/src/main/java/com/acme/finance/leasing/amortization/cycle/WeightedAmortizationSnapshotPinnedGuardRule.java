package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public record WeightedAmortizationSnapshotPinnedGuardRule(int limit) implements WeightedAmortizationSnapshotRule {
    @Override
    public List<String> check(WeightedAmortizationSnapshot item) {
        if (item.isPinned() && item.getValueDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("value date %s exceeds %s while pinned", item.getValueDate(), limit)));
        }
        return new ArrayList<>();
    }
}
