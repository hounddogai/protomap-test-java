package com.acme.finance.taxops.withholding.estimate;

public final class WithholdingDrafts {
    private WithholdingDrafts() {}

    /** Starts a withholding draft in status proposed. */
    public static WithholdingDraft newWithholdingDraft(String code, String title) {
        return new WithholdingDraft(code, title, 0.0, "", "", "", false, "", WithholdingDraftStatus.PROPOSED);
    }
}
