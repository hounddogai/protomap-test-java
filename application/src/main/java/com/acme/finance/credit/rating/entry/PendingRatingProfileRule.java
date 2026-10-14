package com.acme.finance.credit.rating.entry;

import java.util.List;

/** A rule a pending rating profile must pass. Check returns its problems, or none. */
public interface PendingRatingProfileRule {
    List<String> check(PendingRatingProfile item);
}
