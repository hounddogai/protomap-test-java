package com.acme.finance.closeops.journal.forecast;

public final class JournalProposals {
    private JournalProposals() {}

    /** Starts a journal proposal in status idle. */
    public static JournalProposal newJournalProposal(String code, String title) {
        return new JournalProposal(code, title, "", "", "", "", 0, false, 0, "", JournalProposalStatus.IDLE);
    }
}
