package com.acme.finance.credit.rating.snapshot;

import java.util.List;

/** A rule a rating snapshot must pass. Check returns its problems, or none. */
public interface RatingSnapshotRule {
    List<String> check(RatingSnapshot item);
}
