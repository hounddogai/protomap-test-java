package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;

public final class ScheduledCashPositionAgreements {
    private ScheduledCashPositionAgreements() {}

    /** Starts a scheduled cash position agreement in status proposed. */
    public static ScheduledCashPositionAgreement newScheduledCashPositionAgreement(String code, String name) {
        return new ScheduledCashPositionAgreement(
                code,
                name,
                0,
                "",
                0.0,
                new ArrayList<>(),
                ScheduledCashPositionAgreementStatus.PROPOSED);
    }
}
