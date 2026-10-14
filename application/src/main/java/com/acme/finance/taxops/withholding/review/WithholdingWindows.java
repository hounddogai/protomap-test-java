package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;

public final class WithholdingWindows {
    private WithholdingWindows() {}

    /** Starts a withholding window in status draft. */
    public static WithholdingWindow newWithholdingWindow(String code, String title) {
        return new WithholdingWindow(
                code,
                title,
                "",
                0.0,
                0.0,
                0,
                false,
                "",
                "",
                new ArrayList<>(),
                WithholdingWindowStatus.DRAFT);
    }
}
