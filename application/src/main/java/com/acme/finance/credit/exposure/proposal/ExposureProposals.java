package com.acme.finance.credit.exposure.proposal;

public final class ExposureProposals {
    private ExposureProposals() {}

    /** Starts a exposure proposal in status idle. */
    public static ExposureProposal newExposureProposal(String code, String label) {
        return new ExposureProposal(code, label, 0, "", "", ExposureProposalStatus.IDLE);
    }
}
