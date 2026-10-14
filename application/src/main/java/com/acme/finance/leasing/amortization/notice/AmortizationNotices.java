package com.acme.finance.leasing.amortization.notice;

import java.util.HashMap;

public final class AmortizationNotices {
    private AmortizationNotices() {}

    /** Starts a amortization notice in status new. */
    public static AmortizationNotice newAmortizationNotice(String code, String label) {
        return new AmortizationNotice(
                code,
                label,
                0,
                0.0,
                "",
                0.0,
                "",
                false,
                new HashMap<>(),
                0,
                0,
                AmortizationNoticeStatus.NEW);
    }
}
