package com.acme.finance.cashmgmt.sweep.score;

/** One step of the sweep proposal calculation. */
public interface SweepProposalModifier {
    String describe();

    double adjust(SweepProposal item, double value);
}
