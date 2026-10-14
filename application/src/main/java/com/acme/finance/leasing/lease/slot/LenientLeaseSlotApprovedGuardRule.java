package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public record LenientLeaseSlotApprovedGuardRule(double limit) implements LenientLeaseSlotRule {
    @Override
    public List<String> check(LenientLeaseSlot item) {
        if (item.isApproved() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while approved", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
