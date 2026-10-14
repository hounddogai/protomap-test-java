package com.acme.finance.credit.rating.adjustment;

import java.util.List;

/** A rule a rating adjustment must pass. Check returns its problems, or none. */
public interface RatingAdjustmentRule {
    List<String> check(RatingAdjustment item);
}
