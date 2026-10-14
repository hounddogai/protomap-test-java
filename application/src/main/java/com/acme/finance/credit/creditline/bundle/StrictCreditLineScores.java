package com.acme.finance.credit.creditline.bundle;

public final class StrictCreditLineScores {
    private StrictCreditLineScores() {}

    /** Starts a strict credit line score in status created. */
    public static StrictCreditLineScore newStrictCreditLineScore(String code, String label) {
        return new StrictCreditLineScore(code, label, false, "", 0.0, StrictCreditLineScoreStatus.CREATED);
    }
}
