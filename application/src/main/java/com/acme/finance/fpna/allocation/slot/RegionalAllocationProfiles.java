package com.acme.finance.fpna.allocation.slot;

public final class RegionalAllocationProfiles {
    private RegionalAllocationProfiles() {}

    /** Starts a regional allocation profile in status planned. */
    public static RegionalAllocationProfile newRegionalAllocationProfile(String code, String name) {
        return new RegionalAllocationProfile(
                code,
                name,
                0.0,
                0,
                0.0,
                0.0,
                0,
                0.0,
                0,
                "",
                0.0,
                RegionalAllocationProfileStatus.PLANNED);
    }
}
