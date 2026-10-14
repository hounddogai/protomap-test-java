package com.acme.finance.credit.rating.rule;

import java.util.List;

/** A rule a rating mapping must pass. Check returns its problems, or none. */
public interface RatingMappingRule {
    List<String> check(RatingMapping item);
}
