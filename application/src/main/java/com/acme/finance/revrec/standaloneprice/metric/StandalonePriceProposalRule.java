package com.acme.finance.revrec.standaloneprice.metric;

import java.util.List;

/** A rule a standalone price proposal must pass. Check returns its problems, or none. */
public interface StandalonePriceProposalRule {
    List<String> check(StandalonePriceProposal item);
}
