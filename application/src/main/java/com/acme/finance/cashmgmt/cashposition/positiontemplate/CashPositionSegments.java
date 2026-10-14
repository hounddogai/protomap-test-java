package com.acme.finance.cashmgmt.cashposition.positiontemplate;

public final class CashPositionSegments {
    private CashPositionSegments() {}

    /** Starts a cash position segment in status open. */
    public static CashPositionSegment newCashPositionSegment(String code, String title) {
        return new CashPositionSegment(code, title, 0, 0.0, "", false, "", "", CashPositionSegmentStatus.OPEN);
    }
}
