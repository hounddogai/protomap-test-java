package com.acme.finance.regreport.validation.proposal;

public final class ValidationProposals {
    private ValidationProposals() {}

    /** Starts a validation proposal in status requested. */
    public static ValidationProposal newValidationProposal(String code, String label) {
        return new ValidationProposal(code, label, "", "", 0.0, ValidationProposalStatus.REQUESTED);
    }
}
