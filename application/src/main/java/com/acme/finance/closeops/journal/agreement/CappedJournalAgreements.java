package com.acme.finance.closeops.journal.agreement;

public final class CappedJournalAgreements {
    private CappedJournalAgreements() {}

    /** Starts a capped journal agreement in status draft. */
    public static CappedJournalAgreement newCappedJournalAgreement(String code, String label) {
        return new CappedJournalAgreement(
                code,
                label,
                "",
                0,
                0.0,
                0,
                "",
                0.0,
                "",
                "",
                CappedJournalAgreementStatus.DRAFT);
    }
}
