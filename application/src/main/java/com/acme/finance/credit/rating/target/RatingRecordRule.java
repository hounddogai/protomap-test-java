package com.acme.finance.credit.rating.target;

import java.util.List;

/** A rule a rating record must pass. Check returns its problems, or none. */
public interface RatingRecordRule {
    List<String> check(RatingRecord item);
}
