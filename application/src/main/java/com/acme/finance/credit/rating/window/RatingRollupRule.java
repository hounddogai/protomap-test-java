package com.acme.finance.credit.rating.window;

import java.util.List;

/** A rule a rating rollup must pass. Check returns its problems, or none. */
public interface RatingRollupRule {
    List<String> check(RatingRollup item);
}
