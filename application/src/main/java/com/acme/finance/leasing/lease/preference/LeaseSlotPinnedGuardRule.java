package com.acme.finance.leasing.lease.preference;

import java.util.ArrayList;
import java.util.List;

public record LeaseSlotPinnedGuardRule(int limit) implements LeaseSlotRule {
    @Override
    public List<String> check(LeaseSlot item) {
        if (item.isPinned() && item.getUpdatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("updated at %s exceeds %s while pinned", item.getUpdatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
