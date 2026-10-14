package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.List;

/** A rule a strict spend limit proposal must pass. Check returns its problems, or none. */
public interface StrictSpendLimitProposalRule {
    List<String> check(StrictSpendLimitProposal item);
}
