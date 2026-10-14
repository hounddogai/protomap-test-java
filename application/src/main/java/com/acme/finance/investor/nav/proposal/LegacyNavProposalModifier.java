package com.acme.finance.investor.nav.proposal;

/** One step of the legacy nav proposal calculation. */
public interface LegacyNavProposalModifier {
    String describe();

    double adjust(LegacyNavProposal item, double value);
}
