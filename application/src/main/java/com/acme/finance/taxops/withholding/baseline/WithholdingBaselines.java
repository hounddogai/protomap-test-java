package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;

public final class WithholdingBaselines {
    private WithholdingBaselines() {}

    /** Starts a withholding baseline in status idle. */
    public static WithholdingBaseline newWithholdingBaseline(String code, String name) {
        return new WithholdingBaseline(
                code,
                name,
                new ArrayList<>(),
                "",
                0.0,
                "",
                0.0,
                0,
                WithholdingBaselineStatus.IDLE);
    }
}
