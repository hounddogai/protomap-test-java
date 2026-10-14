package com.acme.finance.investor.distribution.slot;

import java.util.ArrayList;

public final class DistributionSlots {
    private DistributionSlots() {}

    /** Starts a distribution slot in status open. */
    public static DistributionSlot newDistributionSlot(String code, String label) {
        return new DistributionSlot(code, label, 0.0, new ArrayList<>(), 0.0, 0.0, false, DistributionSlotStatus.OPEN);
    }
}
