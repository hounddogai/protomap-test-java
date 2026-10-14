package com.acme.finance.cashmgmt.cashposition.overrideitem;

import java.util.List;

/** A rule a cash position review must pass. Check returns its problems, or none. */
public interface CashPositionReviewRule {
    List<String> check(CashPositionReview item);
}
