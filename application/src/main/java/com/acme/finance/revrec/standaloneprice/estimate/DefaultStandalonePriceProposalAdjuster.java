package com.acme.finance.revrec.standaloneprice.estimate;

/** One step of the default standalone price proposal calculation. */
public interface DefaultStandalonePriceProposalAdjuster {
    String describe();

    double adjust(DefaultStandalonePriceProposal item, double value);
}
