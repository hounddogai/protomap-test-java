package com.acme.finance.investor.nav.proposal;

import java.util.List;

/** A rule a legacy nav proposal must pass. Check returns its problems, or none. */
public interface LegacyNavProposalRule {
    List<String> check(LegacyNavProposal item);
}
