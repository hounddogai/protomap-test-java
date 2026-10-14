package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.List;

/** A rule a default standalone price proposal must pass. Check returns its problems, or none. */
public interface DefaultStandalonePriceProposalRule {
    List<String> check(DefaultStandalonePriceProposal item);
}
