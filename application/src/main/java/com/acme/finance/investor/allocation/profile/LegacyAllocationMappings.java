package com.acme.finance.investor.allocation.profile;

public final class LegacyAllocationMappings {
    private LegacyAllocationMappings() {}

    /** Starts a legacy allocation mapping in status open. */
    public static LegacyAllocationMapping newLegacyAllocationMapping(String code, String title) {
        return new LegacyAllocationMapping(
                code,
                title,
                false,
                0,
                "",
                "",
                "",
                0,
                "",
                0,
                0.0,
                LegacyAllocationMappingStatus.OPEN);
    }
}
