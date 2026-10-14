package com.acme.finance.credit.rating.exception;

import java.util.List;

/** A rule a rating exception must pass. Check returns its problems, or none. */
public interface RatingExceptionRule {
    List<String> check(RatingException item);
}
