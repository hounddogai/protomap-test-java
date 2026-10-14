package com.acme.finance.credit.rating.batch;

import java.util.List;

/** A rule a rating preference must pass. Check returns its problems, or none. */
public interface RatingPreferenceRule {
    List<String> check(RatingPreference item);
}
