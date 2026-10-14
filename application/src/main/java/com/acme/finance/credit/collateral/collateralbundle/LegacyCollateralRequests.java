package com.acme.finance.credit.collateral.collateralbundle;

public final class LegacyCollateralRequests {
    private LegacyCollateralRequests() {}

    /** Starts a legacy collateral request in status open. */
    public static LegacyCollateralRequest newLegacyCollateralRequest(String code, String name) {
        return new LegacyCollateralRequest(code, name, "", "", "", 0, LegacyCollateralRequestStatus.OPEN);
    }
}
