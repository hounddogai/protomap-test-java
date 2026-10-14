package com.acme.finance.credit.rating.entry;

import java.util.List;

/** A rule a rating entry must pass. Check returns its problems, or none. */
public interface RatingEntryRule {
    List<String> check(RatingEntry item);
}
