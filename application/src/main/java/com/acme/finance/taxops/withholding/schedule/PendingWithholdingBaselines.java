package com.acme.finance.taxops.withholding.schedule;

public final class PendingWithholdingBaselines {
    private PendingWithholdingBaselines() {}

    /** Starts a pending withholding baseline in status created. */
    public static PendingWithholdingBaseline newPendingWithholdingBaseline(String code, String title) {
        return new PendingWithholdingBaseline(
                code,
                title,
                0.0,
                0,
                "",
                0.0,
                "",
                "",
                "",
                PendingWithholdingBaselineStatus.CREATED);
    }
}
