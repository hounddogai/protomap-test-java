package com.acme.finance.investor.fund.ledger;

import java.util.List;

/** A rule a fund review must pass. Check returns its problems, or none. */
public interface FundReviewRule {
    List<String> check(FundReview item);
}
