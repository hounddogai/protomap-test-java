package com.acme.finance.credit.collateral.assignment;

public final class CollateralMappings {
    private CollateralMappings() {}

    /** Starts a collateral mapping in status open. */
    public static CollateralMapping newCollateralMapping(String code, String label) {
        return new CollateralMapping(code, label, 0, "", false, CollateralMappingStatus.OPEN);
    }
}
