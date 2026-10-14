package com.acme.finance.credit.collateral.batch;

public final class ScheduledCollateralNotices {
    private ScheduledCollateralNotices() {}

    /** Starts a scheduled collateral notice in status open. */
    public static ScheduledCollateralNotice newScheduledCollateralNotice(String code, String name) {
        return new ScheduledCollateralNotice(code, name, 0, 0, "", ScheduledCollateralNoticeStatus.OPEN);
    }
}
