package com.acme.finance.closeops.journal.tier;

public final class RollingJournalAgreements {
    private RollingJournalAgreements() {}

    /** Starts a rolling journal agreement in status planned. */
    public static RollingJournalAgreement newRollingJournalAgreement(String code, String label) {
        return new RollingJournalAgreement(code, label, 0, 0, "", 0.0, 0, "", RollingJournalAgreementStatus.PLANNED);
    }
}
