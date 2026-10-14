package com.acme.finance.taxops.nexus.adjustment;

public final class DefaultNexusAdjustments {
    private DefaultNexusAdjustments() {}

    /** Starts a default nexus adjustment in status requested. */
    public static DefaultNexusAdjustment newDefaultNexusAdjustment(String code, String name) {
        return new DefaultNexusAdjustment(code, name, "", 0, 0, "", DefaultNexusAdjustmentStatus.REQUESTED);
    }
}
