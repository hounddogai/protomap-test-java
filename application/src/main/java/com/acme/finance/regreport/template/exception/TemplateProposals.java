package com.acme.finance.regreport.template.exception;

public final class TemplateProposals {
    private TemplateProposals() {}

    /** Starts a template proposal in status idle. */
    public static TemplateProposal newTemplateProposal(String code, String label) {
        return new TemplateProposal(code, label, 0, 0, 0.0, 0, "", "", "", TemplateProposalStatus.IDLE);
    }
}
