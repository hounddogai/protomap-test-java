package com.acme.finance.credit.creditline.proposal;

public final class CreditLineSegments {
    private CreditLineSegments() {}

    /** Starts a credit line segment in status requested. */
    public static CreditLineSegment newCreditLineSegment(String code, String title) {
        return new CreditLineSegment(code, title, 0, 0.0, 0, CreditLineSegmentStatus.REQUESTED);
    }
}
