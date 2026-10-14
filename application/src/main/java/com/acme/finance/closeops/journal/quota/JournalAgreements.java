package com.acme.finance.closeops.journal.quota;

public final class JournalAgreements {
    private JournalAgreements() {}

    /** Starts a journal agreement in status new. */
    public static JournalAgreement newJournalAgreement(String code, String label) {
        return new JournalAgreement(code, label, "", 0.0, 0.0, "", "", 0, "", 0, 0.0, JournalAgreementStatus.NEW);
    }
}
