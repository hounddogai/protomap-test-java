package com.acme.finance.closeops.periodclose.summary;

public final class PeriodCloseProposals {
    private PeriodCloseProposals() {}

    /** Starts a period close proposal in status planned. */
    public static PeriodCloseProposal newPeriodCloseProposal(String code, String title) {
        return new PeriodCloseProposal(
                code,
                title,
                "",
                0.0,
                "",
                "",
                0.0,
                "",
                "",
                0.0,
                PeriodCloseProposalStatus.PLANNED);
    }
}
