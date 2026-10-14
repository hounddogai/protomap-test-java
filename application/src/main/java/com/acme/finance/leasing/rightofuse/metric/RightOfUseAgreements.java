package com.acme.finance.leasing.rightofuse.metric;

import java.util.HashMap;

public final class RightOfUseAgreements {
    private RightOfUseAgreements() {}

    /** Starts a right of use agreement in status idle. */
    public static RightOfUseAgreement newRightOfUseAgreement(String code, String label) {
        return new RightOfUseAgreement(
                code,
                label,
                new HashMap<>(),
                "",
                0,
                0,
                false,
                "",
                0,
                0,
                RightOfUseAgreementStatus.IDLE);
    }
}
