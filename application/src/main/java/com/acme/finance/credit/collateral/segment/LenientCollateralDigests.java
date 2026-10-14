package com.acme.finance.credit.collateral.segment;

public final class LenientCollateralDigests {
    private LenientCollateralDigests() {}

    /** Starts a lenient collateral digest in status idle. */
    public static LenientCollateralDigest newLenientCollateralDigest(String code, String label) {
        return new LenientCollateralDigest(code, label, "", 0, 0.0, "", LenientCollateralDigestStatus.IDLE);
    }
}
