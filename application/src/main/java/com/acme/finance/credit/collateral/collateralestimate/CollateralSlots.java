package com.acme.finance.credit.collateral.collateralestimate;

public final class CollateralSlots {
    private CollateralSlots() {}

    /** Starts a collateral slot in status idle. */
    public static CollateralSlot newCollateralSlot(String code, String label) {
        return new CollateralSlot(code, label, "", 0, 0, "", 0, "", CollateralSlotStatus.IDLE);
    }
}
