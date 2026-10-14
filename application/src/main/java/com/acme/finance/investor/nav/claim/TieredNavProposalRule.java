package com.acme.finance.investor.nav.claim;

import java.util.List;

/** A rule a tiered nav proposal must pass. Check returns its problems, or none. */
public interface TieredNavProposalRule {
    List<String> check(TieredNavProposal item);
}
