package com.acme.finance.investor.nav.digest;

import java.util.List;

/** A rule a nav proposal must pass. Check returns its problems, or none. */
public interface NavProposalRule {
    List<String> check(NavProposal item);
}
