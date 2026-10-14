package com.acme.finance.credit.collateral.digest;

public final class CollateralDigests {
    private CollateralDigests() {}

    /** Starts a collateral digest in status created. */
    public static CollateralDigest newCollateralDigest(String code, String title) {
        return new CollateralDigest(code, title, 0.0, 0, 0, false, "", 0, CollateralDigestStatus.CREATED);
    }
}
