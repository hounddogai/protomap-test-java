package com.acme.finance.credit.collateral.policy;

public final class LenientCollateralExceptions {
    private LenientCollateralExceptions() {}

    /** Starts a lenient collateral exception in status planned. */
    public static LenientCollateralException newLenientCollateralException(String code, String name) {
        return new LenientCollateralException(
                code,
                name,
                0.0,
                0,
                "",
                0,
                "",
                0,
                0.0,
                "",
                0.0,
                LenientCollateralExceptionStatus.PLANNED);
    }
}
