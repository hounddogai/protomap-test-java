package com.acme.finance.revrec.standaloneprice.metric;

/** One step of the standalone price proposal calculation. */
public interface StandalonePriceProposalStep {
    String describe();

    double adjust(StandalonePriceProposal item, double value);
}
