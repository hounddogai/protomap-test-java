package com.acme.finance.credit.rating.ratingwindow;

import java.util.List;

/** A rule a adaptive rating record must pass. Check returns its problems, or none. */
public interface AdaptiveRatingRecordRule {
    List<String> check(AdaptiveRatingRecord item);
}
