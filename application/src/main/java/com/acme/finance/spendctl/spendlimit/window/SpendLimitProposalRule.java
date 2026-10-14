package com.acme.finance.spendctl.spendlimit.window;

import java.util.List;

/** A rule a spend limit proposal must pass. Check returns its problems, or none. */
public interface SpendLimitProposalRule {
    List<String> check(SpendLimitProposal item);
}
