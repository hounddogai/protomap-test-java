package com.acme.finance.closeops.consolidation.segment;

import java.util.List;

/** A rule a tiered consolidation proposal must pass. Check returns its problems, or none. */
public interface TieredConsolidationProposalRule {
    List<String> check(TieredConsolidationProposal item);
}
