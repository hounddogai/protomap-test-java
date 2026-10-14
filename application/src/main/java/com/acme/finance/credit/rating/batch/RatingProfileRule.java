package com.acme.finance.credit.rating.batch;

import java.util.List;

/** A rule a rating profile must pass. Check returns its problems, or none. */
public interface RatingProfileRule {
    List<String> check(RatingProfile item);
}
