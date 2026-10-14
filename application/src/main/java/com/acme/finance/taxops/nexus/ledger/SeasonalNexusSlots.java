package com.acme.finance.taxops.nexus.ledger;

public final class SeasonalNexusSlots {
    private SeasonalNexusSlots() {}

    /** Starts a seasonal nexus slot in status created. */
    public static SeasonalNexusSlot newSeasonalNexusSlot(String code, String name) {
        return new SeasonalNexusSlot(code, name, 0.0, "", "", 0.0, "", "", "", SeasonalNexusSlotStatus.CREATED);
    }
}
