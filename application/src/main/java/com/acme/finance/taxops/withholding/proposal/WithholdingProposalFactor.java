package com.acme.finance.taxops.withholding.proposal;

/** One step of the withholding proposal calculation. */
public interface WithholdingProposalFactor {
    String describe();

    double adjust(WithholdingProposal item, double value);
}
