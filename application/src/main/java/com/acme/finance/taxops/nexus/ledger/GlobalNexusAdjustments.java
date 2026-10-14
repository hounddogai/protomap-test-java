package com.acme.finance.taxops.nexus.ledger;

public final class GlobalNexusAdjustments {
    private GlobalNexusAdjustments() {}

    /** Starts a global nexus adjustment in status planned. */
    public static GlobalNexusAdjustment newGlobalNexusAdjustment(String code, String name) {
        return new GlobalNexusAdjustment(code, name, 0.0, "", "", 0, GlobalNexusAdjustmentStatus.PLANNED);
    }
}
