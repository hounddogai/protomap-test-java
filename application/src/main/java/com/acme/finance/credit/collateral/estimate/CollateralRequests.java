package com.acme.finance.credit.collateral.estimate;

public final class CollateralRequests {
    private CollateralRequests() {}

    /** Starts a collateral request in status idle. */
    public static CollateralRequest newCollateralRequest(String code, String name) {
        return new CollateralRequest(code, name, "", "", "", 0.0, 0.0, "", 0, 0, 0, CollateralRequestStatus.IDLE);
    }
}
