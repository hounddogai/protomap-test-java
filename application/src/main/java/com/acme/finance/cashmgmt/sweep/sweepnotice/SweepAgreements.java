package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.HashMap;

public final class SweepAgreements {
    private SweepAgreements() {}

    /** Starts a sweep agreement in status idle. */
    public static SweepAgreement newSweepAgreement(String code, String label) {
        return new SweepAgreement(
                code,
                label,
                "",
                0.0,
                0,
                0.0,
                0.0,
                0,
                0,
                new HashMap<>(),
                "",
                SweepAgreementStatus.IDLE);
    }
}
