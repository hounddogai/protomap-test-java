package com.acme.finance.revrec.standaloneprice.target;

public final class StandalonePriceGroups {
    private StandalonePriceGroups() {}

    /** Starts a standalone price group in status new. */
    public static StandalonePriceGroup newStandalonePriceGroup(String code, String name) {
        return new StandalonePriceGroup(code, name, 0.0, "", 0, 0, 0.0, 0.0, StandalonePriceGroupStatus.NEW);
    }
}
