package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public record LenientLeaseSlotRequiredTitleRule(String message) implements LenientLeaseSlotRule {
    @Override
    public List<String> check(LenientLeaseSlot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
