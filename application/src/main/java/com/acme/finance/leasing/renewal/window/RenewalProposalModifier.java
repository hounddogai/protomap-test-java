package com.acme.finance.leasing.renewal.window;

/** One step of the renewal proposal calculation. */
public interface RenewalProposalModifier {
    String describe();

    double adjust(RenewalProposal item, double value);
}
