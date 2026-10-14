package com.acme.finance.credit.covenant.cycle;

public final class CovenantNotices {
    private CovenantNotices() {}

    /** Starts a covenant notice in status proposed. */
    public static CovenantNotice newCovenantNotice(String code, String label) {
        return new CovenantNotice(code, label, 0.0, "", "", "", "", CovenantNoticeStatus.PROPOSED);
    }
}
