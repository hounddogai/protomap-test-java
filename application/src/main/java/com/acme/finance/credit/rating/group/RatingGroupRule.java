package com.acme.finance.credit.rating.group;

import java.util.List;

/** A rule a rating group must pass. Check returns its problems, or none. */
public interface RatingGroupRule {
    List<String> check(RatingGroup item);
}
