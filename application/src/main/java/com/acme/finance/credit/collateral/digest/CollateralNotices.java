package com.acme.finance.credit.collateral.digest;

public final class CollateralNotices {
    private CollateralNotices() {}

    /** Starts a collateral notice in status open. */
    public static CollateralNotice newCollateralNotice(String code, String label) {
        return new CollateralNotice(code, label, 0.0, "", 0, CollateralNoticeStatus.OPEN);
    }
}
