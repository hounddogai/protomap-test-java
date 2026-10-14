package com.acme.finance.credit.rating.threshold;

import java.util.List;

/** A rule a rating proposal must pass. Check returns its problems, or none. */
public interface RatingProposalRule {
    List<String> check(RatingProposal item);
}
