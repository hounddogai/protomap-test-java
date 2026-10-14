package com.acme.finance.credit.rating.agreement;

import java.util.List;

/** A rule a pending rating request must pass. Check returns its problems, or none. */
public interface PendingRatingRequestRule {
    List<String> check(PendingRatingRequest item);
}
