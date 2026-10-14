package com.acme.finance.credit.rating.quota;

import java.util.List;

/** A rule a rating baseline must pass. Check returns its problems, or none. */
public interface RatingBaselineRule {
    List<String> check(RatingBaseline item);
}
