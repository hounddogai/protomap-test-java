package com.acme.finance.credit.rating.request;

import java.util.List;

/** A rule a rating request must pass. Check returns its problems, or none. */
public interface RatingRequestRule {
    List<String> check(RatingRequest item);
}
