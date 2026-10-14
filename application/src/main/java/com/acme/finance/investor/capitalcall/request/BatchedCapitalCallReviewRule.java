package com.acme.finance.investor.capitalcall.request;

import java.util.List;

/** A rule a batched capital call review must pass. Check returns its problems, or none. */
public interface BatchedCapitalCallReviewRule {
    List<String> check(BatchedCapitalCallReview item);
}
