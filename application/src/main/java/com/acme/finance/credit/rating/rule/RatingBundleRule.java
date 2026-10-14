package com.acme.finance.credit.rating.rule;

import java.util.List;

/** A rule a rating bundle must pass. Check returns its problems, or none. */
public interface RatingBundleRule {
    List<String> check(RatingBundle item);
}
