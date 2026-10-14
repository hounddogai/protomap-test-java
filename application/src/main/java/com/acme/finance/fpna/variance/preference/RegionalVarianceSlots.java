package com.acme.finance.fpna.variance.preference;

public final class RegionalVarianceSlots {
    private RegionalVarianceSlots() {}

    /** Starts a regional variance slot in status proposed. */
    public static RegionalVarianceSlot newRegionalVarianceSlot(String code, String name) {
        return new RegionalVarianceSlot(code, name, 0.0, 0.0, 0, 0, "", "", "", RegionalVarianceSlotStatus.PROPOSED);
    }
}
