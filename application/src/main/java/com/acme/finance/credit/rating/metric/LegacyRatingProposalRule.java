package com.acme.finance.credit.rating.metric;

import java.util.List;

/** A rule a legacy rating proposal must pass. Check returns its problems, or none. */
public interface LegacyRatingProposalRule {
    List<String> check(LegacyRatingProposal item);
}
