package com.acme.finance.credit.exposure.proposal;

public final class ScheduledExposureProposals {
    private ScheduledExposureProposals() {}

    /** Starts a scheduled exposure proposal in status open. */
    public static ScheduledExposureProposal newScheduledExposureProposal(String code, String label) {
        return new ScheduledExposureProposal(code, label, false, 0.0, 0, "", ScheduledExposureProposalStatus.OPEN);
    }
}
