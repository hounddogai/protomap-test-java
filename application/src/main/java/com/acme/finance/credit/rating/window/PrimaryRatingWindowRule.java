package com.acme.finance.credit.rating.window;

import java.util.List;

/** A rule a primary rating window must pass. Check returns its problems, or none. */
public interface PrimaryRatingWindowRule {
    List<String> check(PrimaryRatingWindow item);
}
