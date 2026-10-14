package com.acme.finance.investor.capitalcall.window;

import java.util.List;

/** A rule a capital call review must pass. Check returns its problems, or none. */
public interface CapitalCallReviewRule {
    List<String> check(CapitalCallReview item);
}
