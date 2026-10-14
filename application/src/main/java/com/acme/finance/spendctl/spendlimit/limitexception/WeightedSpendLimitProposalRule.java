package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.List;

/** A rule a weighted spend limit proposal must pass. Check returns its problems, or none. */
public interface WeightedSpendLimitProposalRule {
    List<String> check(WeightedSpendLimitProposal item);
}
