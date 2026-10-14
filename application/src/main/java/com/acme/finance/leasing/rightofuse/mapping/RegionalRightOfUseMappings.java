package com.acme.finance.leasing.rightofuse.mapping;

public final class RegionalRightOfUseMappings {
    private RegionalRightOfUseMappings() {}

    /** Starts a regional right of use mapping in status draft. */
    public static RegionalRightOfUseMapping newRegionalRightOfUseMapping(String code, String label) {
        return new RegionalRightOfUseMapping(code, label, 0.0, 0.0, 0.0, RegionalRightOfUseMappingStatus.DRAFT);
    }
}
