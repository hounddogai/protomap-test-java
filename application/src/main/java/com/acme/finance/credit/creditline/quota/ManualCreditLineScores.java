package com.acme.finance.credit.creditline.quota;

public final class ManualCreditLineScores {
    private ManualCreditLineScores() {}

    /** Starts a manual credit line score in status new. */
    public static ManualCreditLineScore newManualCreditLineScore(String code, String label) {
        return new ManualCreditLineScore(
                code,
                label,
                "",
                0.0,
                0.0,
                0.0,
                0,
                "",
                "",
                "",
                ManualCreditLineScoreStatus.NEW);
    }
}
