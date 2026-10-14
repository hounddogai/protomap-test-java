package com.acme.finance.regreport.template.exception;

/** One step of the template proposal calculation. */
public interface TemplateProposalModifier {
    String describe();

    double adjust(TemplateProposal item, double value);
}
